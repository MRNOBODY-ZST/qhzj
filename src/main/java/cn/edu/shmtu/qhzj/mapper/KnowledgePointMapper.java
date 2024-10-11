package cn.edu.shmtu.qhzj.mapper;

import cn.edu.shmtu.qhzj.pojo.knowledgepoint.Edge;
import cn.edu.shmtu.qhzj.pojo.knowledgepoint.LearningCenter;
import cn.edu.shmtu.qhzj.pojo.knowledgepoint.Node;
import cn.edu.shmtu.qhzj.pojo.knowledgepoint.UserProgress;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface KnowledgePointMapper {
    public interface NodeMapper extends BaseMapper<Node> {

    }
    public interface EdgeMapper extends BaseMapper<Edge> {

    }
    public interface LearningCenterMapper extends BaseMapper<LearningCenter> {

    }
    public interface UserProgressMapper extends BaseMapper<UserProgress> {

    }
}
