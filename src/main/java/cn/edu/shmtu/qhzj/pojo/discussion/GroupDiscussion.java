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
@TableName("group_discussion")
public class GroupDiscussion {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String uuid;
    private String title;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private List<GroupDiscussionMember> groupDiscussionMember ;


    @TableField(exist = false)
    private List<GroupDiscussionContent> groupDiscussionContent ;
}