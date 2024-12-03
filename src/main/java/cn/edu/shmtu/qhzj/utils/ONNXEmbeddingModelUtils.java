package cn.edu.shmtu.qhzj.utils;
import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtException;
import ai.onnxruntime.OrtSession;
import ai.onnxruntime.TensorInfo;
import ai.djl.huggingface.tokenizers.HuggingFaceTokenizer;
import ai.djl.ModelException;
import java.io.IOException;
import java.nio.LongBuffer;
import java.nio.file.Paths;
import java.util.Map;

public class ONNXEmbeddingModelUtils {

    private OrtEnvironment env;
    private OrtSession session;
    private HuggingFaceTokenizer tokenizer;

    public ONNXEmbeddingModelUtils(String modelPath) throws OrtException, ModelException, IOException {
        env = OrtEnvironment.getEnvironment();
        session = env.createSession(modelPath);
        tokenizer = HuggingFaceTokenizer.newInstance(Paths.get("src\\main\\resources\\models\\sentence-transformers\\all-mpnet-base-v2\\tokenizer.json"));
    }

    public float[] embed(String text) {
        OnnxTensor inputTensor = null;
        OnnxTensor attentionMaskTensor = null;
        OrtSession.Result result = null;
    
        try {
            // 使用 HuggingFace Tokenizer 将文本转换为 token ID 和 attention mask
            var encoding = tokenizer.encode(text);
            long[] inputData = encoding.getIds();
            long[] attentionMask = encoding.getAttentionMask();
    
            // 将 long[] 转换为 LongBuffer
            LongBuffer inputBuffer = LongBuffer.wrap(inputData);
            LongBuffer maskBuffer = LongBuffer.wrap(attentionMask);
    
            // 设置张量的形状
            long[] inputShape = new long[]{1, inputData.length};
    
            // 创建 ONNX Tensor，使用 LongBuffer
            inputTensor = OnnxTensor.createTensor(env, inputBuffer, inputShape);
            attentionMaskTensor = OnnxTensor.createTensor(env, maskBuffer, inputShape);
    
            // 执行推理
            result = session.run(Map.of(
                "input_ids", inputTensor,
                "attention_mask", attentionMaskTensor
            ));
    
            // 获取推理结果并检查维度
            TensorInfo outputInfo = (TensorInfo) result.get(0).getInfo();
            long[] outputShape = outputInfo.getShape();
            System.out.println("输出张量的维度: ");
            for (long dim : outputShape) {
                System.out.print(dim + " ");
            }
            System.out.println();
    
            // 处理三维张量 (1, seq_len, embedding_dim)
            if (outputShape.length == 3 && outputShape[0] == 1) {
                float[][][] embeddings = (float[][][]) result.get(0).getValue();
                int seqLength = embeddings[0].length;
                int embeddingDim = embeddings[0][0].length;
    
                // 对所有 token 的嵌入取平均值
                float[] averagedEmbedding = new float[embeddingDim];
                for (int i = 0; i < seqLength; i++) {
                    for (int j = 0; j < embeddingDim; j++) {
                        averagedEmbedding[j] += embeddings[0][i][j];
                    }
                }
                for (int j = 0; j < embeddingDim; j++) {
                    averagedEmbedding[j] /= seqLength;
                }
    
                return averagedEmbedding;
            } else if (outputShape.length == 2 && outputShape[0] == 1) {
                float[] embedding = ((float[][]) result.get(0).getValue())[0];
                return embedding;
            } else {
                throw new RuntimeException("ONNX 模型输出的维度不符合预期，期望 2 维或 3 维张量，但得到了 " + outputShape.length + " 维张量。");
            }
    
        } catch (Exception e) {
            throw new RuntimeException("ONNX 模型推理失败: " + e.getMessage(), e);
        } finally {
            if (result != null) {
                result.close();
            }
            if (inputTensor != null) {
                inputTensor.close();
            }
            if (attentionMaskTensor != null) {
                attentionMaskTensor.close();
            }
        }
    }
    

    public void close() {
        try {
            if (session != null) {
                session.close();
            }
            if (env != null) {
                env.close();
            }
        } catch (OrtException e) {
            e.printStackTrace();
        }
    }
}
