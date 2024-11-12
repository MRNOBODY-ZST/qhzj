package cn.edu.shmtu.qhzj.controller.course;

import cn.edu.shmtu.qhzj.annotation.Permission;
import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.enumerate.Role;
import cn.edu.shmtu.qhzj.pojo.course.Course;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.service.course.CourseService;
import cn.edu.shmtu.qhzj.utils.ThreadUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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
    @Permission(minimum = Role.guest)
    public Response<Course> getCourse(@RequestParam String id) {
        return Response.success(ResponseCode.SUCCESS, "success", courseService.getById(id));
    }

    @GetMapping("/all")
    @Permission(minimum = Role.guest)
    public Response<List<Course>> getAllCourse() {
        return null;
    }

    @PostMapping
    public Response<Course> postCourse(@RequestBody Course course) {
        courseService.save(course);
        return Response.success(ResponseCode.SUCCESS, "success", course);
    }

    @PatchMapping
    public Response<Course> patchCourse(@RequestBody Course course) {
        Map<String, Object> claims = ThreadUtils.get();
        String user_role = (String) claims.get("role");
        if (user_role.equals("teacher")) {
            courseService.updateById(course);
            return Response.success(ResponseCode.SUCCESS, "success", course);
        } else {
            return Response.error(ResponseCode.ERROR, "Permission Denied");
        }
    }

//    @RequestMapping("/user")
//    public class CourseUserConroller {
//        @GetMapping
//        public Response
//    }
}
