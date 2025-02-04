package cn.edu.shmtu.qhzj.mapper.discussion;


import cn.edu.shmtu.qhzj.pojo.discussion.DiscissionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussionMember;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussion;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussionContent;
import cn.edu.shmtu.qhzj.pojo.discussion.Topic;

import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface DiscussionMapper {
    public interface DiscussionReplyMapper extends BaseMapper<DiscissionReply> {

    }
    public interface DiscussionTopicMapper extends BaseMapper<Topic> {

    }
    public interface GroupDiscussionMapper extends BaseMapper<GroupDiscussion> {
    }
    public interface GroupDiscussionMemberMapper extends BaseMapper<GroupDiscussionMember> {

    }
    public interface GroupDiscussionContentMapper extends BaseMapper<GroupDiscussionContent> {

    }
}

