package cn.edu.shmtu.qhzj.config;

import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@Component
@ConfigurationProperties(prefix = "minio")
public class MinioConfig {
    @Getter
    private static String endpoint;
    @Getter
    private static String accessKey;
    @Getter
    private static String secretKey;
    @Getter
    private static String bucketName;
    @Getter
    private static Integer port;
}
