package cn.edu.shmtu.qhzj.service;

import cn.edu.shmtu.qhzj.pojo.User;

public interface UserService {
    User findById(String id);

    void register(String id, String username, String password, String email, String role);

    void updateById(User user);
}
