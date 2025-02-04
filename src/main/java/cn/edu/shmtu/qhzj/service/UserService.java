package cn.edu.shmtu.qhzj.service;

import cn.edu.shmtu.qhzj.enumerate.RegexPattern;
import cn.edu.shmtu.qhzj.pojo.User;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

public interface UserService extends IService<User> {

    public void register(String id, String username, @Pattern(regexp = RegexPattern.PASSWORD) String password, @Email String email, String role);
    public User changeUserInfo(User user , String username, String password, @Email String email);
}
