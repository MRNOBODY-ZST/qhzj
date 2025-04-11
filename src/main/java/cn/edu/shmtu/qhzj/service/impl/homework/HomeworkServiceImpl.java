package cn.edu.shmtu.qhzj.service.impl.homework;

import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.DiscussionReplyMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.DiscussionTopicMapper;
import cn.edu.shmtu.qhzj.mapper.discussion.DiscussionMapper.GroupDiscussionMapper;
import cn.edu.shmtu.qhzj.mapper.homework.HomeworkMapper;
import cn.edu.shmtu.qhzj.mapper.homework.HomeworkMongoMapper;
import cn.edu.shmtu.qhzj.pojo.discussion.DiscissionReply;
import cn.edu.shmtu.qhzj.pojo.discussion.GroupDiscussion;
import cn.edu.shmtu.qhzj.pojo.homework.Homework;
import cn.edu.shmtu.qhzj.pojo.homework.HomeworkMongo;
import cn.edu.shmtu.qhzj.pojo.homework.Questions;
import cn.edu.shmtu.qhzj.service.homework.HomeworkService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class HomeworkServiceImpl extends ServiceImpl<HomeworkMapper, Homework> implements HomeworkService {

    HomeworkMapper homeworkMapper;
    HomeworkMongoMapper homeworkMongoMapper;

    @Autowired
    public HomeworkServiceImpl(HomeworkMapper homeworkMapper,
                               HomeworkMongoMapper homeworkMongoMapper) {
        this.homeworkMapper = homeworkMapper;
        this.homeworkMongoMapper = homeworkMongoMapper;
    }

    
    private HomeworkMongo insertMongoHomeworkContents(String courseId, String title , String type ,String userId,List<Questions> questions) {
        HomeworkMongo homeworkMongo = new HomeworkMongo();
        homeworkMongo.setHomeworkName(title);
        String uuid = UUID.randomUUID().toString();
        homeworkMongo.setUuid(uuid);
        homeworkMongo.setUserId(userId);
        homeworkMongo.setCourseId(courseId);     
        homeworkMongo.setType(type);
        homeworkMongo.setQuestions(questions);
        return homeworkMongo;
        
    }
    
    public Homework getHomeworkDetailsByCourseId(String courseId) {
        QueryWrapper<Homework> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("course_id", courseId);
        return this.baseMapper.selectOne(queryWrapper);
    }

    public void  creatHomework(String courseId, String title , String type, String resubmit , Date endTime ,List<Questions> questions) {
        Date now = new Date();
        HomeworkMongo homeworkContents = insertMongoHomeworkContents(courseId, title, type, null, questions);
        Homework homework = new Homework( null ,courseId , title, type , null , resubmit, now, now, endTime,homeworkContents);
        homeworkMapper.insert(homework);
        
    }

    public Homework  getOneHomeworkWithQuestions(String courseId, String title ) {
        Homework Homework = homeworkMapper.selectOne(
            new QueryWrapper<Homework>()
                .eq("course_id", courseId)
                .eq("title", title)
        );
        HomeworkMongo HomeworkMongo = homeworkMongoMapper.selectOne(
            new QueryWrapper<HomeworkMongo>()
                .eq("course_id", courseId)
                .eq("homework_name", title)
        );

        Homework.setHomeworkQuestions(HomeworkMongo);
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
