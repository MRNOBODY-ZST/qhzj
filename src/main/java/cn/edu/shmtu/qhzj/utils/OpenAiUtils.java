package cn.edu.shmtu.qhzj.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.util.List;

public class OpenAiUtils {

    // 构建 OpenAI 请求 JSON
    public static String buildOpenAiRequest(String prompt, String model, String apiKey) {
        // 构建请求体
        String json = String.format("{\"model\":\"%s\",\"messages\":[{\"role\":\"user\",\"content\":\"%s\"}]}",
                model, prompt);
        return json;
    }

    // 解析 OpenAI 响应 JSON
    public static String parseOpenAiResponse(String responseBody) {
        try {
            // 解析 OpenAI 响应
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> responseMap = objectMapper.readValue(responseBody, new TypeReference<Map<String, Object>>() {});

            // 获取 choices 数组
            List<Map<String, Object>> choices = (List<Map<String, Object>>) responseMap.get("choices");

            if (choices != null && !choices.isEmpty()) {
                Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                if (message != null) {
                    return message.get("content").toString(); // 获取 content
                }
            }
            return "抱歉，没有返回有效的回答。";
        } catch (Exception e) {
            return "解析 OpenAI 响应时出错：" + e.getMessage();
        }
    }
}
