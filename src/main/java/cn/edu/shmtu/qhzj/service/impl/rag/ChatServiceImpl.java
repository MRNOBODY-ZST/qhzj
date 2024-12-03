package cn.edu.shmtu.qhzj.service.impl.rag;

import cn.edu.shmtu.qhzj.config.ElasticSearchConfig;
import cn.edu.shmtu.qhzj.config.OpenAiConfig;
import cn.edu.shmtu.qhzj.service.rag.ChatService;
import dev.langchain4j.store.embedding.elasticsearch.ElasticsearchEmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingSearchResult;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.data.embedding.Embedding;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.RequestBody;
import okhttp3.MediaType;
import com.fasterxml.jackson.databind.ObjectMapper;

import cn.edu.shmtu.qhzj.utils.ONNXEmbeddingModelUtils;
import cn.edu.shmtu.qhzj.utils.OpenAiUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    private final EmbeddingStore<TextSegment> vectorStore;
    private final OpenAiConfig openAiConfig;
    private final ONNXEmbeddingModelUtils embeddingModel;
    private final OkHttpClient okHttpClient;

    @Autowired
    public ChatServiceImpl(ElasticSearchConfig elasticSearchConfig,
                           OpenAiConfig openAiConfig,
                           ONNXEmbeddingModelUtils embeddingModel) throws IOException {

        this.vectorStore = ElasticsearchEmbeddingStore.builder()
                .restClient(elasticSearchConfig.elasticsearchRestClient())
                .indexName(elasticSearchConfig.getIndexName())
                .build();
        this.openAiConfig = openAiConfig;
        this.embeddingModel = embeddingModel;
        this.okHttpClient = new OkHttpClient();
    }

    @Override
    public String chat(String question) {
        try {
            // 使用嵌入模型生成文本的嵌入向量
            float[] embeddingArray = embeddingModel.embed(question);
            Embedding embedding = new Embedding(embeddingArray);

            // 从向量数据库中检索相似性结果
            EmbeddingSearchRequest request = EmbeddingSearchRequest.builder()
                    .queryEmbedding(embedding)
                    .maxResults(5)
                    .build();
            EmbeddingSearchResult<TextSegment> searchResult = vectorStore.search(request);
            List<EmbeddingMatch<TextSegment>> matches = searchResult.matches();

            // 整合结果，格式化 Prompt
            StringBuilder resultBuilder = new StringBuilder();
            for (EmbeddingMatch<TextSegment> match : matches) {
                resultBuilder.append(match.embedded().text()).append("\n");
            }

            String prompt = String.format("问题: %s，搜索结果: %s，请基于这些信息回答用户问题。如果不确定请回答：抱歉，我不知道。", question, resultBuilder.toString());
            prompt = prompt.replace("\n", " ");
            System.out.println("Prompt: " + prompt);

            // 构建 OpenAI 请求并发送
            String jsonRequest = OpenAiUtils.buildOpenAiRequest(prompt, openAiConfig.getModelName(), openAiConfig.getApiKey());

            MediaType mediaType = MediaType.parse("application/json");
            RequestBody body = RequestBody.create(jsonRequest, mediaType);
            Request okRequest = new Request.Builder()
                    .url(openAiConfig.getApiUrl())
                    .header("Authorization", "Bearer " + openAiConfig.getApiKey())
                    .post(body)
                    .build();

            // 发送请求并接收响应
            try (Response response = okHttpClient.newCall(okRequest).execute()) {
                if (!response.isSuccessful()) {
                    return "Error: " + response.code() + " " + response.body().string();
                }

                String responseBody = response.body().string();
                System.out.println("Raw response: " + responseBody);

                // 使用 Utils 中的方法解析 OpenAI 响应并返回结果
                return OpenAiUtils.parseOpenAiResponse(responseBody);
            }

        } catch (Exception e) {
            return "抱歉，处理您的请求时发生了错误：" + e.getMessage();
        }
    }

    @Override
    public String query(String question) {
        return chat(question);  // 重用 chat 方法
    }
}
