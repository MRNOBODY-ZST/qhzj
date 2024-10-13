package cn.edu.shmtu.qhzj.service.impl.course;

import cn.edu.shmtu.qhzj.mapper.course.KnowledgeGraphMapper;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Edge;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.LearningCenter;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Node;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.UserProgress;
import cn.edu.shmtu.qhzj.service.course.KnowledgeGraphService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

public class KnowledgeGraphServiceImpl implements KnowledgeGraphService {
    public static class NodeService extends ServiceImpl<KnowledgeGraphMapper.NodeMapper, Node> implements KnowledgeGraphService.NodeService {

    }

    public static class EdgeService extends ServiceImpl<KnowledgeGraphMapper.EdgeMapper, Edge> implements KnowledgeGraphService.EdgeService {

    }

    public static class LearningCenterService extends ServiceImpl<KnowledgeGraphMapper.LearningCenterMapper, LearningCenter> implements KnowledgeGraphService.LearningCenterService {

    }

    public static class UserProgressService extends ServiceImpl<KnowledgeGraphMapper.UserProgressMapper, UserProgress> implements KnowledgeGraphService.UserProgressService {

    }
}
