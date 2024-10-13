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
    public Integer id;
    public Integer userId;
    public Integer knowledgePointId;
    public String progress;
}
