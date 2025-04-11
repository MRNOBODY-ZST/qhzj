package cn.edu.shmtu.qhzj.service.discussion;
import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussion;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussionMember;



public interface GroupDiscussionService extends IService<GroupDiscussion> {
    void createGroupDiscussion(String title, List<GroupDiscussionMember> groupDiscussionMember);
    GroupDiscussion getOneGroupDiscussionWithReplies(String groupUuid);
    List<GroupDiscussion> getThreeGroupDiscussion();
    List<GroupDiscussion> getAllGroupDiscussion();
    void createGroupDiscussionReply(String userId ,String groupId, String content, Boolean multimedia);



}
