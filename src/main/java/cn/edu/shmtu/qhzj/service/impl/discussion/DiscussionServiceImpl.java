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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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

import java.util.Date;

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
        Date now = new Date();
        Topic topic = new Topic(null, user_id, title, content, now, now, is_open, null);
        discussionTopicMapper.insert(topic);
    }

    @Override
    public List<Topic> getAllTopics() {
        QueryWrapper<Topic> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("create_time");  // 按创建时间降序排序
        return discussionTopicMapper.selectList(wrapper);
    }
    @Override
    public Topic getOneTopicWithReplies(Long topicId) {
        Topic topic = discussionTopicMapper.selectById(topicId);
        if (topic != null) {
            List<Reply> replies = discussionReplyMapper.selectList(
                new QueryWrapper<Reply>()
                    .eq("topic_id", topicId.toString())
                    .orderBy(true, true, "create_time")  // 按创建时间升序排序
            );
            
            // 确保 Reply 类包含所有必要的字段
            for (Reply reply : replies) {
            }
            
            topic.setReplies(replies);
        }
        return topic;
    }

    @Override
    public Topic getOneTopic(Long topicId) {
        return discussionTopicMapper.selectById(topicId);
    }

    @Override
    public List<Topic> patchOneTopics(long discussionTopicId ,String user_id, String title, String content, boolean is_open) {

       
        Date updateDateTime = new Date();
        Topic discussionTopic = new Topic( discussionTopicId, user_id , title, content, null, updateDateTime, true, null);
        discussionTopicMapper.updateById(discussionTopic);
        return discussionTopicMapper.selectList(null);

    }

    @Override
    public void  createReply(String user_id, String topic_id, String content) {
        Reply reply = discussionReplyMapper.selectById(topic_id);

        Date formatDateTime = new Date();
        Reply discussionReplyNew = new Reply( null, user_id , topic_id, content, formatDateTime, formatDateTime);
        discussionReplyMapper.insert(discussionReplyNew);
        // return discussionReplyMapper.selectList(null);


 

    }


    


}
