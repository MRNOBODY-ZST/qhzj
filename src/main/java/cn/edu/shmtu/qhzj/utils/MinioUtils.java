package cn.edu.shmtu.qhzj.utils;

import cn.edu.shmtu.qhzj.config.MinioConfig;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.http.Method;

import java.util.concurrent.TimeUnit;


public class MinioUtils {

    public MinioClient minioClient = MinioClient
            .builder()
            .endpoint(MinioConfig.getEndpoint(), MinioConfig.getPort(), false)
            .credentials(MinioConfig.getAccessKey(), MinioConfig.getSecretKey())
            .build();

    public String getFile(String bucketName, String objectName) {
        try {
            return minioClient.getPresignedObjectUrl(GetPresignedObjectUrlArgs
                    .builder()
                    .method(Method.GET)
                    .bucket(bucketName)
                    .object(objectName)
                    .expiry(2, TimeUnit.HOURS)
                    .build());
        } catch (Exception e) {
            return null;
        }
    }

}
