package cn.edu.shmtu.qhzj.service.impl;

import cn.edu.shmtu.qhzj.mapper.CourseMapper;
import cn.edu.shmtu.qhzj.pojo.Course;
import cn.edu.shmtu.qhzj.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseMapper courseMapper;

    public Course findById(String id) {
        return courseMapper.selectById(id);
    }

    public List<Course> findById(List<String> id) {
        return courseMapper.selectBatchIds(id);
    }

    public void insertCourse(Course course) {
        courseMapper.insert(course);
    }

    public void updateCourse(Course course) {
        courseMapper.updateById(course);
    }

}
