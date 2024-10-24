package cn.edu.shmtu.qhzj.pojo.course.knowledgegraph;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("knowledge_point_learning_center")
public class LearningCenter {
    private String id;
    private String knowledgePointNodeId;
    private String content;
}
