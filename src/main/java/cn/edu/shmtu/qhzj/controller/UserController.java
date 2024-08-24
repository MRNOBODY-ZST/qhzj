package cn.edu.shmtu.qhzj.controller;

import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.User;
import cn.edu.shmtu.qhzj.service.UserService;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@MapperScan("cn.edu.shmtu.qhzj")
public class UserController {

    private UserService userService;

    @PostMapping("/register")
    public Response register(String username, String password) {
        User user = userService.findByUserName(username);
        if (user == null) {
            userService.register(username, password);
            return Response.success();
        } else {
            return Response.error(ResponseCode.ERROR,"User Already Exists",null);
        }
    }
}
