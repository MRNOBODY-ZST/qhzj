package cn.edu.shmtu.qhzj.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAiConfig {

    @Value("${openai.api_key}")
    private String apiKey;

    @Value("${openai.temperature}")
    private double temperature;

    @Value("${openai.api_url}")
    private String apiUrl;

    @Value("${openai.api_name}")
    private String apiName;

    public String getApiKey() {
        
        return apiKey;
    }

    public double getTemperature() {
        return temperature;
    }

    public String getApiUrl() {
        return apiUrl;
    }

    public String getModelName() {
        return apiName;
    }
}
