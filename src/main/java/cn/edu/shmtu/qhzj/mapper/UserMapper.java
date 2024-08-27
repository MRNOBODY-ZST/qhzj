package cn.edu.shmtu.qhzj.mapper;

import cn.edu.shmtu.qhzj.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM user WHERE id=#{id}")
    User findById(String id);

    @Insert("INSERT INTO user(id,username,password,uuid,create_time,update_time,email,role,status) " +
            "VALUES(#{id},#{username},#{encryptPassword},#{uuid},now(),now(),#{email},#{role},#{status})")
    void addUser(String id, String uuid, String username, String encryptPassword, String email, String role, Integer status);

}
