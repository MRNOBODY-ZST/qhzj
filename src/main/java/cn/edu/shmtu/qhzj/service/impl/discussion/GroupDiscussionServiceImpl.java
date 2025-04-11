package cn.edu.shmtu.qhzj.service.impl.discussion;

import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.DiscussionReplyMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.GroupDiscussionMemberMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.GroupDiscussionContentMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.GroupDiscussionMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.DiscussionTopicMapper;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscissionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussionMember;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussionMember.MemberRole;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussion;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussionContent;
import cn.edu.shmtu.qhzj.pojo.discussion.Topic;
import cn.edu.shmtu.qhzj.service.discussion.DiscussionService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.UUID;

import org.nd4j.nativeblas.Nd4jCpu.identity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.Date;
import cn.edu.shmtu.qhzj.service.discussion.GroupDiscussionService;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscissionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.Topic;



@Service
public class GroupDiscussionServiceImpl extends ServiceImpl<DiscussionMapper.GroupDiscussionMapper, GroupDiscussion> implements GroupDiscussionService {

    private final GroupDiscussionMapper GroupDiscussionMapper;
    private final GroupDiscussionMemberMapper GroupDiscussionMemberMapper;
    private final GroupDiscussionContentMapper GroupDiscussionContentMapper;


    public GroupDiscussionServiceImpl(GroupDiscussionMapper GroupDiscussionMapper
                                    ,GroupDiscussionMemberMapper GroupDiscussionMemberMapper
                                    ,GroupDiscussionContentMapper GroupDiscussionContentMapper) {
        this.GroupDiscussionMapper = GroupDiscussionMapper;
        this.GroupDiscussionMemberMapper = GroupDiscussionMemberMapper;
        this.GroupDiscussionContentMapper = GroupDiscussionContentMapper;
    }


    public void createGroupDiscussion(String title, List<GroupDiscussionMember> groupDiscussionMember) {
        Date now = new Date();
        GroupDiscussion groupDiscussion = new GroupDiscussion();
        String uuid = UUID.randomUUID().toString();
        groupDiscussion.setId(null);
        groupDiscussion.setTitle(title);
        groupDiscussion.setUuid(uuid);
        groupDiscussion.setCreateTime(null);
        groupDiscussion.setUpdateTime(null);
        GroupDiscussionMapper.insert(groupDiscussion);
        

            // 遍历所有成员，为每个成员创建一条记录
        for (GroupDiscussionMember member : groupDiscussionMember) {
            GroupDiscussionMember groupDiscussionMemberin = new GroupDiscussionMember(null, uuid  , member.getUserId(), null , member.getMemberRole());
            GroupDiscussionMemberMapper.insert(groupDiscussionMemberin);
        }
    }

    @Override
    public GroupDiscussion getOneGroupDiscussionWithReplies(String groupUuid) {
        // 查询讨论组
        GroupDiscussion group = GroupDiscussionMapper.selectOne(
            new QueryWrapper<GroupDiscussion>()
                .eq("uuid", groupUuid)
        );
        if (group == null) {
            return null; // 或者抛出自定义异常
        }
    
        // 查询讨论组成员
        QueryWrapper<GroupDiscussionMember> memberWrapper = new QueryWrapper<>();
        memberWrapper.eq("group_uuid", groupUuid);
        List<GroupDiscussionMember> members = GroupDiscussionMemberMapper.selectList(memberWrapper);
        group.setGroupDiscussionMember(members);
    
        // 查询讨论组内容
        QueryWrapper<GroupDiscussionContent> contentWrapper = new QueryWrapper<>();
        contentWrapper.eq("group_uuid", groupUuid);
        List<GroupDiscussionContent> contents = GroupDiscussionContentMapper.selectList(contentWrapper);
        group.setGroupDiscussionContent(contents);
    
        return group;
    }
    

    public List<GroupDiscussion> getThreeGroupDiscussion() {
        List<GroupDiscussion> groupDiscussion = GroupDiscussionMapper.selectList(
            new QueryWrapper<GroupDiscussion>()
                .orderByAsc("update_time")  // 按创建时间升序排序
                .last("limit 3")
        );
        return groupDiscussion;
    }

    public List<GroupDiscussion> getAllGroupDiscussion() {
        List<GroupDiscussion> groupDiscussion = GroupDiscussionMapper.selectList(
            new QueryWrapper<GroupDiscussion>()
                .orderByAsc("update_time")  // 按创建时间升序排序
        );
        return groupDiscussion;
    }



    public void createGroupDiscussionReply(String userId ,String groupUuid, String content, Boolean multimedia) {
        Date now = new Date();
        GroupDiscussionContent groupDiscussionContent = new GroupDiscussionContent(null,userId, groupUuid, content, multimedia ,null,null);
        GroupDiscussionContentMapper.insert(groupDiscussionContent);

    }




}
