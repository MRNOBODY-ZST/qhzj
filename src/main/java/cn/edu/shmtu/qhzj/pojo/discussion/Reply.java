package cn.edu.shmtu.qhzj.pojo.discussion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("discussion_reply")
public class Reply {
    private Long id;
    private String userId;
    private String topicId;
    private String content;
    private Date createTime;
    private Date updateTime;
}