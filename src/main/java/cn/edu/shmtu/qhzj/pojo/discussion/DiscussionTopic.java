package cn.edu.shmtu.qhzj.pojo.discussion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor

@TableName("discussion_topic")
public class DiscussionTopic {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String user_id;
    private String title;
    private String content;
    private LocalDateTime create_time;
    private LocalDateTime update_time;
    private boolean is_open;



}
