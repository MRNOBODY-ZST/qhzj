package cn.edu.shmtu.qhzj.pojo.discussion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;






@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("DiscussionReply")
public class DiscussionReply{
    private String id;
    private String user_id;
    private String topic_id;
    private String content;
    private LocalDateTime create_time;
    private LocalDateTime update_time;

}
