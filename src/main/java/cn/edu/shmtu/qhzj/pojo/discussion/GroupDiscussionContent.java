package cn.edu.shmtu.qhzj.pojo.discussion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("group_discussion_content")
public class GroupDiscussionContent {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String userId;
    private String groupUuid;
    private String content;
    private Boolean multimedia;  //是否包含多媒体内容
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
}
