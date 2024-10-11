package cn.edu.shmtu.qhzj.service.impl;

import cn.edu.shmtu.qhzj.mapper.CourseMapper;
import cn.edu.shmtu.qhzj.pojo.course.Course;
import cn.edu.shmtu.qhzj.service.CourseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {

}
