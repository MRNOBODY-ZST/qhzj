package cn.edu.shmtu.qhzj.service.impl.discussion;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.mapper.UserMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.DiscussionReplyMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.DiscussionTopicMapper;
import cn.edu.shmtu.qhzj.pojo.discussion.Reply;
import cn.edu.shmtu.qhzj.pojo.discussion.Topic;
import cn.edu.shmtu.qhzj.service.discussion.DiscussionService;

import org.springframework.http.HttpStatus;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class DiscussionServiceImpl extends ServiceImpl<DiscussionMapper.DiscussionTopicMapper, Topic> implements DiscussionService {

    @Autowired
    private final DiscussionTopicMapper discussionTopicMapper;
    private final DiscussionReplyMapper discussionReplyMapper;

    
    @Autowired
    public DiscussionServiceImpl(DiscussionTopicMapper discussionTopicMapper,
                                 DiscussionReplyMapper discussionReplyMapper) {
        this.discussionTopicMapper = discussionTopicMapper;
        this.discussionReplyMapper = discussionReplyMapper;
    }

    @Override
    public void createTopic(String user_id, String title, String content, boolean is_open) {

        LocalDateTime formatDateTime = LocalDateTime.now();
        Topic discussionTopic = new Topic( null, user_id , title, content, formatDateTime, formatDateTime, true);
        discussionTopicMapper.insert(discussionTopic);
    }

    @Override
    public List<Topic> getAllTopics() {
        return discussionTopicMapper.selectList(null);

    }

    @Override
    public List<Topic> patchOneTopics(long discussionTopicId ,String user_id, String title, String content, boolean is_open) {

       
        LocalDateTime updateDateTime = LocalDateTime.now();
        Topic discussionTopic = new Topic( discussionTopicId, user_id , title, content, null, updateDateTime, true);
        discussionTopicMapper.updateById(discussionTopic);
        return discussionTopicMapper.selectList(null);

    }

    @Override
    public void  createReply(String user_id, String topic_id, String content) {
        Reply reply = discussionReplyMapper.selectById(topic_id);

        LocalDateTime formatDateTime = LocalDateTime.now();
        Reply discussionReplyNew = new Reply( null, user_id , topic_id, content, formatDateTime, formatDateTime);
        discussionReplyMapper.insert(discussionReplyNew);
        // return discussionReplyMapper.selectList(null);


 

    }


    


}
