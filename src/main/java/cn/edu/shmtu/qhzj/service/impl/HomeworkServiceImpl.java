package cn.edu.shmtu.qhzj.service.impl;

import cn.edu.shmtu.qhzj.mapper.HomeworkMapper;
import cn.edu.shmtu.qhzj.pojo.Homework;
import cn.edu.shmtu.qhzj.service.HomeworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HomeworkServiceImpl implements HomeworkService {

    @Autowired
    private HomeworkMapper homeworkMapper;

    @Override
    public Homework findById(String homeworkId) {
        return homeworkMapper.selectById(homeworkId);
    }

    @Override
    public void insertHomework(Homework homework) {
        homeworkMapper.insert(homework);
    }
}
