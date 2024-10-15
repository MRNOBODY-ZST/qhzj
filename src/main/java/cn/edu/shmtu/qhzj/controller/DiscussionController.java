package cn.edu.shmtu.qhzj.controller;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscussionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscussionTopic;
import cn.edu.shmtu.qhzj.pojo.discussion.User;
import cn.edu.shmtu.qhzj.service.DiscussionService;
import cn.edu.shmtu.qhzj.utils.ThreadUtils;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import java.util.stream.Collectors;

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



    @PostMapping(value = "/createDiscussionTopic")
    public Response<Void> createDiscussionTopic(@RequestBody DiscussionTopic discussionTopic){
        // logger.info("Received POST request to /api/discussion");

        Map<String,Object> claims = ThreadUtils.get();
        String id = (String) claims.get("id");

       if (discussionTopic.getContent() != null && discussionTopic.getTitle() != null) {

            discussionService.createDiscussionTopic(id,discussionTopic.getTitle(),discussionTopic.getContent(),true);
            
            return Response.success(ResponseCode.SUCCESS, "success", null);
        } else{
            return Response.error(ResponseCode.ERROR, "Content or Title is null");
        }
            // discussionService.save(discussionTopic); 

    }


    @PostMapping(value = "/createDiscussionReply/{discussionReplyId}")
    public Response<Void> createDiscussionReply( @PathVariable String discussionReplyId , @RequestBody DiscussionReply discussionReply){
        // logger.info("Received POST request to /api/discussion");

        Map<String,Object> claims = ThreadUtils.get();
        String id = (String) claims.get("id");


       if (discussionReply.getContent() != null ) {

            discussionService.createDiscussionReply(id ,discussionReplyId,discussionReply.getContent());
            
            return Response.success(ResponseCode.SUCCESS, "success", null);
        } else{
            return Response.error(ResponseCode.ERROR, "Content or Title is null");
        }


    }




    @PostMapping
    public Response<List<DiscussionTopic>> getDiscussionTopics() {

        List<DiscussionTopic> discussionTopics = (List<DiscussionTopic>) discussionService.getAllDiscussionTopics();
        if (discussionTopics == null || discussionTopics.isEmpty()) {
            return Response.success(ResponseCode.ERROR, "No discussion topics found", null);
        } else {
            return Response.success(ResponseCode.SUCCESS, "Success", discussionTopics);
        }

    }

    @PatchMapping(value = "/{discussionTopicId}")
    public Response<List<DiscussionTopic>> patchDiscussionTopics( @PathVariable long discussionTopicId,@RequestBody DiscussionTopic updateDiscussionTopic) {

        Map<String,Object> claims = ThreadUtils.get();
        String id = (String) claims.get("id");

        
        if (updateDiscussionTopic == null ) {
            
            return Response.error(ResponseCode.ERROR, "No discussion topics found");
        } else {
            List<DiscussionTopic> discussionTopics = (List<DiscussionTopic>) discussionService.getOneDiscussionTopics( discussionTopicId ,id,updateDiscussionTopic.getTitle() , updateDiscussionTopic.getContent(),true);
            return Response.success(ResponseCode.SUCCESS, "Success", discussionTopics);
        }


    }





}