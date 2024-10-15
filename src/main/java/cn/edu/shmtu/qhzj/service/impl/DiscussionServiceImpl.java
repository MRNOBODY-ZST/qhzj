package cn.edu.shmtu.qhzj.service.impl;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.mapper.DiscussionMapper;
import cn.edu.shmtu.qhzj.mapper.DiscussionMapper.DiscussionTopicMapper;
import cn.edu.shmtu.qhzj.mapper.DiscussionMapper.DiscussionReplyMapper;
import cn.edu.shmtu.qhzj.mapper.UserMapper;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscussionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscussionTopic;
import cn.edu.shmtu.qhzj.pojo.discussion.User;
import cn.edu.shmtu.qhzj.service.DiscussionService;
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
public class DiscussionServiceImpl extends ServiceImpl<DiscussionMapper.DiscussionTopicMapper, DiscussionTopic> implements DiscussionService {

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
    public void createDiscussionTopic(String user_id, String title, String content, boolean is_open) {

        LocalDateTime formatDateTime = LocalDateTime.now();
        DiscussionTopic discussionTopic = new DiscussionTopic( null, user_id , title, content, formatDateTime, formatDateTime, true);
        discussionTopicMapper.insert(discussionTopic);
    }

    @Override
    public List<DiscussionTopic> getAllDiscussionTopics() {
        return discussionTopicMapper.selectList(null);

    }

    @Override
    public List<DiscussionTopic> getOneDiscussionTopics(long discussionTopicId ,String user_id, String title, String content, boolean is_open) {

       
        LocalDateTime updateDateTime = LocalDateTime.now();
        DiscussionTopic discussionTopic = new DiscussionTopic( discussionTopicId, user_id , title, content, null, updateDateTime, true);
        discussionTopicMapper.updateById(discussionTopic);
        return discussionTopicMapper.selectList(null);

    }

    @Override
    public void  createDiscussionReply(String user_id, String topic_id, String content) {
        DiscussionReply discussionReply = discussionReplyMapper.selectById(topic_id);

        LocalDateTime formatDateTime = LocalDateTime.now();
        DiscussionReply discussionReplyNew = new DiscussionReply( null, user_id , topic_id, content, formatDateTime, formatDateTime);
        discussionReplyMapper.insert(discussionReplyNew);
        // return discussionReplyMapper.selectList(null);


 

    }


    


}
