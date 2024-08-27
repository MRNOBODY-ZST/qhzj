package cn.edu.shmtu.qhzj.pojo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class User {
    //String id, String uuid, String username, String encryptPassword, String email, String role, Integer status
    private String id;
    private UUID uuid;
    private String username;
    private String password;
    private String email;
    private String role;
    private String status;
}
