package cn.edu.shmtu.qhzj.mapper;

import cn.edu.shmtu.qhzj.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM user WHERE username=#{username}")
    User findByUserName(String username);

    @Insert("INSERT INTO user(username,password,create_time,update_time) " +
            "VALUES(#{username},#{encryptPassword}),now(),now()")
    void addUser(String username, String encryptPassword);

}
