package cn.edu.shmtu.qhzj.controller;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.course.Course;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.service.CourseService;
import cn.edu.shmtu.qhzj.utils.ThreadUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/course")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    private CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public Response<Course> getCourse(String course_id) {
        Map<String, Object> claims = ThreadUtils.get();
        String user_role = (String) claims.get("role");
        if (user_role.equals("teacher")) {
            return Response.success(ResponseCode.SUCCESS, "success", courseService.getById(course_id));
        } else {
            return Response.error(ResponseCode.ERROR, "Permission Denied");
        }
    }

    @PostMapping
    public Response<Course> postCourse(Course course) {
        Map<String, Object> claims = ThreadUtils.get();
        String user_role = (String) claims.get("role");
        if (user_role.equals("teacher")) {
            courseService.save(course);
            return Response.success(ResponseCode.SUCCESS, "success", course);
        } else {
            return Response.error(ResponseCode.ERROR, "Permission Denied");
        }
    }

    @PatchMapping
    public Response<Course> patchCourse(Course course) {
        Map<String, Object> claims = ThreadUtils.get();
        String user_role = (String) claims.get("role");
        if (user_role.equals("teacher")) {
            courseService.updateById(course);
            return Response.success(ResponseCode.SUCCESS, "success", course);
        } else {
            return Response.error(ResponseCode.ERROR, "Permission Denied");
        }
    }

    @RestController
    @RequestMapping("/knowledgePoint")
    public static class KnowledgePoint {
        @GetMapping
        public Response<String> getKnowledgePoint(String course_id) {
            return Response.success(ResponseCode.SUCCESS, "success", "knowledge point");
        }

        @PostMapping
        public Response<String> postKnowledgePoint(String course_id) {
            return Response.success(ResponseCode.SUCCESS, "success", "knowledge point");
        }
    }
}
