package cn.edu.shmtu.qhzj.pojo.discussion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("group_discussion_content")
public class GroupDiscussionContent {
    private Long id;
    private String userId;
    private String groupUuid;
    private String content;
    private Boolean multimedia;  //是否包含多媒体内容
    private Date createTime;
    private Date updateTime;
    
}
