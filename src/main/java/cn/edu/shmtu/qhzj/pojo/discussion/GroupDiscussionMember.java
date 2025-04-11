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

import org.checkerframework.checker.units.qual.s;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("group_discussion_member")
public class GroupDiscussionMember {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String groupUuid;
    private String userId;
    private LocalDateTime joinTime;
    private Integer memberRole; //= MemberRole.MEMBER; // 默认普通成员



    public static class MemberRole {
        public static final int GROUP_OWNER = 2;
        public static final int ADMIN = 1;
        public static final int MEMBER = 0;
        }

    

   

}