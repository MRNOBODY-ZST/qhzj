package cn.edu.shmtu.qhzj.service.impl.homework;

import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.GroupDiscussionMapper;
import cn.edu.shmtu.qhzj.mapper.homework.HomeworkMapper;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscissionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussion;
import cn.edu.shmtu.qhzj.pojo.homework.Homework;
import cn.edu.shmtu.qhzj.service.homework.HomeworkService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class HomeworkServiceImpl extends ServiceImpl<HomeworkMapper, Homework> implements HomeworkService {

    HomeworkMapper homeworkMapper;

    public Homework getHomeworkDetailsByCourseId(String courseId) {
        QueryWrapper<Homework> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("course_id", courseId);
        return this.baseMapper.selectOne(queryWrapper);
    }

    public void  creatHomework(String courseId, String title , String type, String resubmit , Date endTime) {
        Date now = new Date();
        Homework homework = new Homework( null ,courseId , title, type , null , resubmit, now, now, endTime);
        homeworkMapper.insert(homework);
    }

    public Homework  getOneHomeworkWithQuestions(String courseId, String title ) {
        Homework Homework = homeworkMapper.selectOne(
            new QueryWrapper<Homework>()
                .eq("course_id", courseId)
        );

        return Homework;
    }

    public List<Homework> getHomeworks() {
        List<Homework> Homeworks = homeworkMapper.selectList(
            new QueryWrapper<Homework>()
                .orderByAsc("update_time")  // 按创建时间升序排序
        );
        return Homeworks;
    }




}
