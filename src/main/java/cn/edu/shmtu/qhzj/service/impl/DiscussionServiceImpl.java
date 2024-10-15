package cn.edu.shmtu.qhzj.service.impl;

import cn.edu.shmtu.qhzj.mapper.DiscussionMapper;
import cn.edu.shmtu.qhzj.mapper.DiscussionMapper.DiscussionTopicMapper;
import cn.edu.shmtu.qhzj.mapper.UserMapper;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscussionTopic;
import cn.edu.shmtu.qhzj.pojo.discussion.User;
import cn.edu.shmtu.qhzj.service.DiscussionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DiscussionServiceImpl extends ServiceImpl<DiscussionMapper.DiscussionTopicMapper, DiscussionTopic> implements DiscussionService {

    @Autowired
    private final DiscussionTopicMapper discussionTopicMapper;

    
    public DiscussionServiceImpl(DiscussionTopicMapper discussionTopicMapper) {
        this.discussionTopicMapper = discussionTopicMapper;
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


    


}
