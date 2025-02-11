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
@TableName("discussion_reply")
public class DiscissionReply {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String userId;
    private String topicId;
    private String content;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}