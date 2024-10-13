package cn.edu.shmtu.qhzj.controller.homework;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.homework.Homework;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.service.homework.HomeworkService;
import cn.edu.shmtu.qhzj.utils.ThreadUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/homework")
public class HomeworkController {

    private final HomeworkService homeworkService;

    @Autowired
    private HomeworkController(HomeworkService homeworkService) {
        this.homeworkService = homeworkService;
    }

    @GetMapping
    public Response<Homework> getHomework(String homeworkId) {
        return Response.success(ResponseCode.SUCCESS, "success", homeworkService.getById(homeworkId));
    }

    @PostMapping
    public Response<Homework> postHomework(Homework homework) {
        Map<String,Object> claims = ThreadUtils.get();
        claims.get("role");
        if (claims.get("role").equals("teacher")) {
            homeworkService.save(homework);
            return Response.success(ResponseCode.SUCCESS, "success", null);
        } else {
            return Response.error(ResponseCode.ERROR, "Permission Denied");
        }
    }
}
