package cn.edu.shmtu.qhzj.controller;

import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.User;
import cn.edu.shmtu.qhzj.service.UserService;
import cn.edu.shmtu.qhzj.utils.CryptoUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public Response<User> login(String id, String password) {
        User user = userService.findById(id);
        if (user == null || !user.getPassword().equals(CryptoUtils.md5Encryption(password))) {
            return Response.error(ResponseCode.ERROR, "Incorrect username or password");
        } else {
            return Response.success(ResponseCode.SUCCESS, "success", null);
        }
    }

}
