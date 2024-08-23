package cn.edu.shmtu.qhzj.pojo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {
    private Integer userId;
    private String userName;
    private String userPassword;
    private String userEmail;
    private String userPicture;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
