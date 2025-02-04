package cn.edu.shmtu.qhzj.controller.discussion;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscissionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussion;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussionContent;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussionMember;
import cn.edu.shmtu.qhzj.pojo.discussion.Topic;
import cn.edu.shmtu.qhzj.service.discussion.GroupDiscussionService;
import cn.edu.shmtu.qhzj.utils.ThreadUtils;
import lombok.Getter;
import lombok.Setter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clearspring.analytics.stream.quantile.TDigest.Group;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/groupdiscussion")

public class GroupDiscussionController {

    private final GroupDiscussionService groupDiscussionService;
    // private static final Logger logger = LoggerFactory.getLogger(DiscussionController.class);



    @Autowired
    private GroupDiscussionController(GroupDiscussionService groupDiscussionService) {
        this.groupDiscussionService = groupDiscussionService;
    }



    @GetMapping(value = "/hello")
    public String hello(){
        return "hello";

    }

    public static class GroupDiscussionRequest {
        @Getter @Setter
        private String title;

        @Getter @Setter
        private List<GroupDiscussionMember> groupDiscussionMember;
    }
        



    @PostMapping("/createGroupDiscussion")
    public Response<Void> createGroupDiscussion(@RequestBody GroupDiscussionRequest request) {

        String title = request.title;
        List<GroupDiscussionMember> groupDiscussionMembers = request.groupDiscussionMember;

        if (title == null || title.isEmpty() || groupDiscussionMembers == null || groupDiscussionMembers.isEmpty()) {
            return Response.error(ResponseCode.ERROR, "Content or Title or Members are missing");
        }else{

            groupDiscussionService.createGroupDiscussion(title, groupDiscussionMembers);
            return Response.success(ResponseCode.SUCCESS, "Group discussion created successfully", null);
        }
    }

    @PostMapping(value = "/allGroupDiscussion")
    public Response<List<GroupDiscussion>> postAllGroupDiscussions(){

        Map<String,Object> claims = ThreadUtils.get();
        String id = (String) claims.get("id");
        List<GroupDiscussion> groupDiscussions = groupDiscussionService.getAllGroupDiscussion();

       if (groupDiscussions != null ) {
            
            return Response.success(ResponseCode.SUCCESS, "success", groupDiscussions);
        } else{
            return Response.error(ResponseCode.ERROR, "Content or Title is null");
        }


    }


    @PostMapping
    public Response<List<GroupDiscussion>> PostThreeGroupDiscussions(){


        Map<String,Object> claims = ThreadUtils.get();
        String id = (String) claims.get("id");
        List<GroupDiscussion> groupDiscussions = groupDiscussionService.getThreeGroupDiscussion();

       if (groupDiscussions != null ) {
            
            return Response.success(ResponseCode.SUCCESS, "success", groupDiscussions);
        } else{
            return Response.error(ResponseCode.ERROR, "Content or Title is null");
        }


    }



    @PostMapping(value = "/{groupUuid}")
    public Response<Void> postOneReplie(@RequestBody GroupDiscussionContent groupDiscussionContent ,@PathVariable String groupUuid){


        Map<String,Object> claims = ThreadUtils.get();
        String id =  (String)claims.get("id");
        groupDiscussionService.createGroupDiscussionReply(id,groupUuid, groupDiscussionContent.getContent(), groupDiscussionContent.getMultimedia());

       if (groupDiscussionContent.getContent() != null ) {
            
            return Response.success(ResponseCode.SUCCESS, "success", null);
        } else{
            return Response.error(ResponseCode.ERROR, "Content or Title is null");
        }


    }


    @GetMapping(value = "/{groupUuid}")
    public Response<GroupDiscussion> getOneGroupDiscussionWithReplies(@PathVariable String groupUuid){


        Map<String,Object> claims = ThreadUtils.get();
        String id = (String) claims.get("id");
        GroupDiscussion group = groupDiscussionService.getOneGroupDiscussionWithReplies(groupUuid);

       if (group != null ) {
            
            return Response.success(ResponseCode.SUCCESS, "success", group);
        } else{
            return Response.error(ResponseCode.ERROR, "Content or Title is null");
        }


    }









}