package cn.edu.shmtu.qhzj.pojo.homework;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "homework")
public class HomeworkAnswersMongo {
    @Id
    private String id;
    private String homeworkName;
    private String uuid;
    private String userId;
    private String courseId;
    private String type;
    private LocalDateTime submitTime;
    private String submissionNum;
    private Integer score;

}
