package cn.edu.shmtu.qhzj.pojo.course.knowledgegraph;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("knowledge_point_node")
public class Node {
    private String id;
    private String courseId;
    private String content;
    private String difficulty;
    private String importance;
    private Integer groupId;
    private Integer type;
}
