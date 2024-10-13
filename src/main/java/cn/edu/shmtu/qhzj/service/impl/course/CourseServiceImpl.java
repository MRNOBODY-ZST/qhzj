package cn.edu.shmtu.qhzj.service.impl.course;

import cn.edu.shmtu.qhzj.mapper.course.CourseMapper;
import cn.edu.shmtu.qhzj.pojo.course.Course;
import cn.edu.shmtu.qhzj.service.course.CourseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {

}
