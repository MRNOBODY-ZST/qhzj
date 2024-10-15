package cn.edu.shmtu.qhzj.mapper;

import cn.edu.shmtu.qhzj.pojo.discussion.User;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscussionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscussionTopic;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface DiscussionMapper {
    public interface UserMapper extends BaseMapper<User> {

    }
    public interface DiscussionReplyMapper extends BaseMapper<DiscussionReply> {

    }
    public interface DiscussionTopicMapper extends BaseMapper<DiscussionTopic> {

    }


}

