package cn.edu.shmtu.qhzj.controller;

import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.User;
import cn.edu.shmtu.qhzj.service.UserService;
import cn.edu.shmtu.qhzj.utils.CryptoUtils;
import cn.edu.shmtu.qhzj.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping(value = "/register")
    public Response<Void> register(String id, String username, String password, String email, String role, Integer status) {
        User user = userService.findById(id);
        if (user == null) {
            userService.register(id, username, password, email, role, status);
            return Response.success(ResponseCode.SUCCESS, "success", null);
        } else {
            return Response.error(ResponseCode.ERROR, "User Already Exists");
        }
    }

    @PostMapping(value = "/login")
    public Response<String> login(String id, String password) {
        User user = userService.findById(id);
        if (user == null || !user.getPassword().equals(CryptoUtils.md5Encryption(password))) {
            return Response.error(ResponseCode.INVALID_CREDENTIALS, "Incorrect username or password");
        } else {
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", id);
            claims.put("username", user.getUsername());
            return Response.success(ResponseCode.SUCCESS, "success", JwtUtils.encode(claims));
        }
    }

}
