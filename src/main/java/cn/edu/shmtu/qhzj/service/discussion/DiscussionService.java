package cn.edu.shmtu.qhzj.service.discussion;

import cn.edu.shmtu.qhzj.pojo.discussion.DiscissionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.Topic;


import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.IService;


public interface DiscussionService extends IService<Topic> {
    // void createTopic(DiscussionTopic topic);
    // DiscussionTopic getTopicById(String id);
    List<Topic> getAllTopics();
    Topic getOneTopicWithReplies(Long topicId);
    Topic getOneTopic(Long topicId);
    List<Topic> patchOneTopics(long discussionTopicId ,String user_id, String title, String content, boolean is_open );
    void createTopic(String user_id, String title, String content, boolean is_open);
    void createReply(String user_id, String topic_id, String content);
    // void createReply(DiscussionReply reply);
    // List<DiscussionReply> getRepliesByTopicId(String topicId);

}
