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
@TableName("group_discussion")
public class GroupDiscussion {
    private Long id;
    private String uuid;
    private String title;
    private Date createTime;
    private Date updateTime;

    @TableField(exist = false)
    private List<GroupDiscussionMember> groupDiscussionMember ;


    @TableField(exist = false)
    private List<GroupDiscussionContent> groupDiscussionContent ;
}