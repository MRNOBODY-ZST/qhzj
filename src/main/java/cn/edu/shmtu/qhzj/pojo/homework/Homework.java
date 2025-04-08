package cn.edu.shmtu.qhzj.pojo.homework;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

import com.baomidou.mybatisplus.annotation.TableField;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Homework {
    private String id;
    private String courseId;
    private String title;
    private String type;
    private String submissionNum;
    private String resubmit;
    private Date createTime;
    private Date updateTime;
    private Date endTime;
    @TableField(exist = false)
    private HomeworkMongo homeworkQuestions;
}
