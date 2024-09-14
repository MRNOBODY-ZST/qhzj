package cn.edu.shmtu.qhzj.service;

import cn.edu.shmtu.qhzj.pojo.Homework;

public interface HomeworkService {
    public Homework findById(String homeworkId);
    public void insertHomework(Homework homework);
}
