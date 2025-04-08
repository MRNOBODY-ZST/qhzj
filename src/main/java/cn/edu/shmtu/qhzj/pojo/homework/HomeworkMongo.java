package cn.edu.shmtu.qhzj.pojo.homework;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;



@Data
@Document(collection = "homework")
public class HomeworkMongo {

    @Id
    private String id;
    private String homeworkName;
    private String uuid;
    private String userId;
    private String courseId;
    private String type;
    private List<Questions> questions;

}
    