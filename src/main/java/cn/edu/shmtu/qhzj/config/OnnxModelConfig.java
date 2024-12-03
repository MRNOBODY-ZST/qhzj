package cn.edu.shmtu.qhzj.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cn.edu.shmtu.qhzj.utils.ONNXEmbeddingModelUtils;

@Configuration
public class OnnxModelConfig {

    @Value("${onnx.model.path}")
    private String modelPath;

    @Bean
    public ONNXEmbeddingModelUtils onnxEmbeddingModel() throws Exception {
        return new ONNXEmbeddingModelUtils(modelPath);
    }
}
