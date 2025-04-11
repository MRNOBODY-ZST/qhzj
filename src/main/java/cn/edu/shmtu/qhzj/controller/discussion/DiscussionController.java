package cn.edu.shmtu.qhzj.controller.discussion;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscissionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.Topic;
import cn.edu.shmtu.qhzj.service.discussion.DiscussionService;
import cn.edu.shmtu.qhzj.utils.ThreadUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/discussion")

public class DiscussionController {

    private final DiscussionService discussionService;
    // private static final Logger logger = LoggerFactory.getLogger(DiscussionController.class);



    @Autowired
    private DiscussionController(DiscussionService discussionService) {
        this.discussionService = discussionService;
    }



    @GetMapping(value = "/hello")
    public String hello(){
        return "hello";

    }



    @PostMapping(value = "/createTopic")
    public Response<Void> createTopic(@RequestBody Topic discussionTopic){
        // logger.info("Received POST request to /api/discussion");

        Map<String,Object> claims = ThreadUtils.get();
        String id = (String) claims.get("id");

       if (discussionTopic.getContent() != null && discussionTopic.getTitle() != null) {

            discussionService.createTopic(id,discussionTopic.getTitle(),discussionTopic.getContent(),true);
            
            return Response.success(ResponseCode.SUCCESS, "success", null);
        } else{
            return Response.error(ResponseCode.ERROR, "Content or Title is null");
        }
            // discussionService.save(discussionTopic); 

    }


    @PostMapping(value = "/createReply/{topicId}")
    public Response<Void> createReply( @PathVariable String topicId , @RequestBody DiscissionReply reply){
        // logger.info("Received POST request to /api/discussion");

        Map<String,Object> claims = ThreadUtils.get();
        String id = (String) claims.get("id");


       if (reply.getContent() != null ) {

            discussionService.createReply(id ,topicId,reply.getContent());
            
            return Response.success(ResponseCode.SUCCESS, "success", null);
        } else{
            return Response.error(ResponseCode.ERROR, "Content or Title is null");
        }


    }

    // @PostMapping(value = "/{topicId}/getAllReply")
    // public Response<Topic> getAllReply( @PathVariable long topicId , @PathVariable String replyId) {

    //     Topic Topics =  discussionService.getOneTopic(topicId);
    //     if (Topics == null ) {
    //         return Response.error(ResponseCode.ERROR, "No discussion topics found");
    //     } else {
            
    //         return Response.success(ResponseCode.SUCCESS, "Success", Topics);
            
    //     }

    // }




    @PostMapping
    public Response<List<Topic>> getTopics() {

        List<Topic> Topics =  discussionService.getAllTopics();
        if (Topics == null || Topics.isEmpty()) {
            return Response.error(ResponseCode.ERROR, "No discussion topics found");
        } else {
            
            return Response.success(ResponseCode.SUCCESS, "Success", Topics);
            
        }

    }


    @PostMapping("/{topicId}")
    public Response<Topic> getOneTopicAndReply(@PathVariable Long topicId) {
        Topic topic = discussionService.getOneTopicWithReplies(topicId);
        if (topic == null) {
            return Response.error(ResponseCode.ERROR, "No discussion topic found");
        } else {
            return Response.success(ResponseCode.SUCCESS, "Success", topic);
        }
    }

    @PostMapping("/topic/{topicId}")
    public Response<Topic> getOneTopic(@PathVariable Long topicId) {
        Topic topic = discussionService.getOneTopic(topicId);
        if (topic == null) {
            return Response.error(ResponseCode.ERROR, "No discussion topic found");
        } else {
            return Response.success(ResponseCode.SUCCESS, "Success", topic);
        }
    }



    @PatchMapping(value = "/{topicId}")
    public Response<List<Topic>> patchTopics( @PathVariable long topicId,@RequestBody Topic updateTopic) {

        Map<String,Object> claims = ThreadUtils.get();
        String id = (String) claims.get("id");

        
        if (updateTopic == null ) {
            
            return Response.error(ResponseCode.ERROR, "No discussion topics found");
        } else {
            List<Topic> Topics = (List<Topic>) discussionService.patchOneTopics( topicId ,id,updateTopic.getTitle() , updateTopic.getContent(),true);
            return Response.success(ResponseCode.SUCCESS, "Success", Topics);
        }


    }





}