package cn.edu.shmtu.qhzj.service;

import cn.edu.shmtu.qhzj.pojo.User;

public interface UserService {
    User findByUserName(String username);
    void register(String username, String password);
}
