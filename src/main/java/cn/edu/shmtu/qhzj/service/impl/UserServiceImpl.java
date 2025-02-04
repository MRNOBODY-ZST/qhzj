package cn.edu.shmtu.qhzj.service.impl;

import cn.edu.shmtu.qhzj.annotation.AllowAnonymous;
import cn.edu.shmtu.qhzj.enumerate.RegexPattern;
import cn.edu.shmtu.qhzj.mapper.UserMapper;
import cn.edu.shmtu.qhzj.pojo.User;
import cn.edu.shmtu.qhzj.service.UserService;
import cn.edu.shmtu.qhzj.utils.CryptoUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.Date;
import java.util.UUID;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final UserMapper userMapper;

    @Autowired
    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override

    public void register(String id, String username, @Pattern(regexp = RegexPattern.PASSWORD) String password, @Email String email, String role) {
        Date now = new Date();
        User user = new User(id, UUID.randomUUID().toString(), username, null, CryptoUtils.md5Encryption(password), email, role, "1", now, now);
        userMapper.insert(user);
    }

    
    @Override
    public User changeUserInfo(User user , String username, String password, @Email String email) {
        Date now = new Date();
        user.setUpdateTime(now);
        user.setUsername(username);
        user.setPassword(CryptoUtils.md5Encryption(password));
        user.setEmail(email);
        userMapper.updateById(user);
        return user;
    }

}
