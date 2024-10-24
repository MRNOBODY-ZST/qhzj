package cn.edu.shmtu.qhzj.controller.course.knowledgegraph;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.LearningCenter;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.LearningCenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/course/knowledgeGraph/learningCenter")
public class LearningCenterController {

    private final LearningCenterService learningCenterService;

    @Autowired
    public LearningCenterController(LearningCenterService learningCenterService) {
        this.learningCenterService = learningCenterService;
    }

    @GetMapping
    public Response<LearningCenter> getNode(@RequestParam Integer nodeId) {
        return Response.success(ResponseCode.SUCCESS, "success", learningCenterService.getById(nodeId));
    }

    @PostMapping
    public Response<LearningCenter> postNode(@RequestBody LearningCenter learningCenter) {
        learningCenterService.save(learningCenter);
        return Response.success(ResponseCode.SUCCESS, "success", learningCenter);
    }

    @PatchMapping
    public Response<LearningCenter> patchNode(@RequestBody LearningCenter learningCenter) {
        learningCenterService.updateById(learningCenter);
        return Response.success(ResponseCode.SUCCESS, "success", learningCenter);
    }
}
