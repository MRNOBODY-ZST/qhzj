package cn.edu.shmtu.qhzj.service;

import cn.edu.shmtu.qhzj.pojo.discussion.DiscussionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscussionTopic;
import cn.edu.shmtu.qhzj.pojo.discussion.User;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.IService;


public interface DiscussionService extends IService<DiscussionTopic> {
    // void createTopic(DiscussionTopic topic);
    // DiscussionTopic getTopicById(String id);
    List<DiscussionTopic> getAllDiscussionTopics();
    List<DiscussionTopic> getOneDiscussionTopics(long discussionTopicId ,String user_id, String title, String content, boolean is_open );
    void createDiscussionTopic(String user_id, String title, String content, boolean is_open);
    void createDiscussionReply(String user_id, String topic_id, String content);
    // void createReply(DiscussionReply reply);
    // List<DiscussionReply> getRepliesByTopicId(String topicId);

}
