package cn.edu.shmtu.qhzj.service.impl;

import cn.edu.shmtu.qhzj.mapper.UserMapper;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.User;
import cn.edu.shmtu.qhzj.service.UserService;
import cn.edu.shmtu.qhzj.utils.CryptoUtils;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findById(String id) {
        return userMapper.findById(id);
    }

    @Override
    public void register(String id, String username, String password, String email, String role, Integer status) {
        userMapper.addUser(id,UUID.nameUUIDFromBytes(id.getBytes()).toString(),username,CryptoUtils.md5Encryption(password),email,role,status);
    }
}
