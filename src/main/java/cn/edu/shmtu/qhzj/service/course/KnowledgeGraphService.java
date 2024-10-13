package cn.edu.shmtu.qhzj.service.course;

import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Edge;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.LearningCenter;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Node;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.UserProgress;
import com.baomidou.mybatisplus.extension.service.IService;

public interface KnowledgeGraphService {
    public interface NodeService extends IService<Node> {

    }

    public interface EdgeService extends IService<Edge> {

    }

    public interface LearningCenterService extends IService<LearningCenter> {

    }

    public interface UserProgressService extends IService<UserProgress> {

    }
}
