package cn.edu.shmtu.qhzj.pojo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class User {
    private Integer userId;
    private String userName;
    private String userPassword;
    private String userEmail;
    private String userPicture;

    private UUID userUUID = UUID.fromString(userId.toString());

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
