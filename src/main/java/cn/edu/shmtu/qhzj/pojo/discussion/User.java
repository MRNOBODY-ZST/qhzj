package cn.edu.shmtu.qhzj.pojo.discussion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableName;


@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("User")
public class User {
    private String id;
    private String uuid;
    private String name;
    private String email;


}
