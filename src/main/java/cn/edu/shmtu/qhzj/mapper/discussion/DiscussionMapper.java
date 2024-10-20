package cn.edu.shmtu.qhzj.mapper.discussion;


import cn.edu.shmtu.qhzj.pojo.discussion.Reply;
import cn.edu.shmtu.qhzj.pojo.discussion.Topic;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface DiscussionMapper {
    public interface DiscussionReplyMapper extends BaseMapper<Reply> {

    }
    public interface DiscussionTopicMapper extends BaseMapper<Topic> {

    }


}

