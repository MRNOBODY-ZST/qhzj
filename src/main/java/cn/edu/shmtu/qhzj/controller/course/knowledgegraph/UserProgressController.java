package cn.edu.shmtu.qhzj.controller.course.knowledgegraph;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.UserProgress;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.UserProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/course/knowledgeGraph/userProgress")
public class UserProgressController {

    private final UserProgressService userProgressService;

    @Autowired
    public UserProgressController (UserProgressService userProgressService) {
        this.userProgressService = userProgressService;
    }

    @GetMapping
    public Response<UserProgress> getNode(@RequestParam Integer nodeId) {
        return Response.success(ResponseCode.SUCCESS, "success", userProgressService.getById(nodeId));
    }

    @PostMapping
    public Response<UserProgress> postNode(@RequestBody UserProgress userProgress) {
        userProgressService.save(userProgress);
        return Response.success(ResponseCode.SUCCESS, "success", userProgress);
    }

    @PatchMapping
    public Response<UserProgress> patchNode(@RequestBody UserProgress userProgress) {
        userProgressService.updateById(userProgress);
        return Response.success(ResponseCode.SUCCESS, "success", userProgress);
    }
}
