package cn.edu.shmtu.qhzj.service;

import cn.edu.shmtu.qhzj.pojo.Course;

import java.util.List;

public interface CourseService {
    public Course findById(String id);
    public List<Course> findById(List<String> id);
    public void insertCourse(Course course);
    public void updateCourse(Course course);
}
