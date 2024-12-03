package cn.edu.shmtu.qhzj.config;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.transport.ElasticsearchTransport;
import co.elastic.clients.transport.rest_client.RestClientTransport;
import co.elastic.clients.json.jackson.JacksonJsonpMapper;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ElasticSearchConfig {

    @Value("${elasticsearch.cloud_id}")
    private String cloudId;

    @Value("${elasticsearch.user}")
    private String user;

    @Value("${elasticsearch.password}")
    private String password;

    @Value("${elasticsearch.index_name}")
    private String indexName;

    @Bean
    public RestClient elasticsearchRestClient() {
        try {
            // 创建认证提供者，用于连接 Elastic Cloud
            BasicCredentialsProvider credentialsProvider = new BasicCredentialsProvider();
            credentialsProvider.setCredentials(AuthScope.ANY, new UsernamePasswordCredentials(user, password));

            // 创建 RestClientBuilder，使用云 ID 连接 ElasticSearch
            RestClientBuilder builder = RestClient.builder(cloudId)
                    .setHttpClientConfigCallback(httpClientBuilder ->
                            httpClientBuilder.setDefaultCredentialsProvider(credentialsProvider)
                    );

            return builder.build();
        } catch (Exception e) {
            // 记录错误日志并抛出运行时异常
            throw new RuntimeException("Failed to create Elasticsearch RestClient: " + e.getMessage(), e);
        }
    }

    @Bean
    public ElasticsearchClient elasticsearchClient() {
        try {
            RestClient restClient = elasticsearchRestClient();
            // 创建用于 Elasticsearch Java Client 的 Transport
            ElasticsearchTransport transport = new RestClientTransport(restClient, new JacksonJsonpMapper());

            // 返回 Elasticsearch Client
            return new ElasticsearchClient(transport);
        } catch (Exception e) {
            // 记录错误日志并抛出运行时异常
            throw new RuntimeException("Failed to create Elasticsearch client: " + e.getMessage(), e);
        }
    }

    // 新增方法获取索引名称
    public String getIndexName() {
        return indexName;
    }
}
