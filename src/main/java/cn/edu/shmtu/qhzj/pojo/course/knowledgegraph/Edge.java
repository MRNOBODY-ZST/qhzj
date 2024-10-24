package cn.edu.shmtu.qhzj.pojo.course.knowledgegraph;

import com.baomidou.mybatisplus.annotation.TableField;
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
    @TableField("id_1")
    private String id1;
    @TableField("id_2")
    private String id2;
    private String courseId;
    private String groupId;
    private String relationship;
}
