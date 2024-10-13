package cn.edu.shmtu.qhzj.pojo.course.knowledgegraph;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("knowledge_point_edge")
public class Edge {
    private String id;
    private String from;
    private String to;
    private String courseId;
    private String groupId;
    private String relationship;
}
