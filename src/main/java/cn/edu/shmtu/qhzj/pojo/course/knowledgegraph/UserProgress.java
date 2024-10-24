package cn.edu.shmtu.qhzj.pojo.course.knowledgegraph;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("knowledge_point_user_progress")
public class UserProgress {
    private Integer id;
    private Integer userId;
    private Integer knowledgePointId;
    private String progress;
}
