package cn.edu.shmtu.qhzj.service.impl;

import cn.edu.shmtu.qhzj.enumerate.RegexPattern;
import cn.edu.shmtu.qhzj.mapper.UserMapper;
import cn.edu.shmtu.qhzj.pojo.User;
import cn.edu.shmtu.qhzj.service.UserService;
import cn.edu.shmtu.qhzj.utils.CryptoUtils;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findById(String id) {
        return userMapper.selectById(id);
    }

    @Override
    public void register(String id, String username, @Pattern(regexp = RegexPattern.PASSWORD) String password, @Email String email, String role) {
        User user = new User();
        user = new User(id, UUID.randomUUID().toString(), username, null,CryptoUtils.md5Encryption(password), email, role, "1", LocalDateTime.now(), LocalDateTime.now());
        userMapper.insert(user);
    }

    @Override
    public void updateById(User user) {
        user.setUpdateTime(LocalDateTime.now());
        userMapper.updateById(user);
    }
}
