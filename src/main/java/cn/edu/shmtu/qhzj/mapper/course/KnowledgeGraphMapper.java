package cn.edu.shmtu.qhzj.mapper.course;

import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Edge;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.LearningCenter;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Node;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.UserProgress;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface KnowledgeGraphMapper {
    public interface NodeMapper extends BaseMapper<Node> {

    }

    public interface EdgeMapper extends BaseMapper<Edge> {

    }

    public interface LearningCenterMapper extends BaseMapper<LearningCenter> {

    }

    public interface UserProgressMapper extends BaseMapper<UserProgress> {

    }
}
