package cn.edu.shmtu.qhzj.service.impl.course.knowledgegraph;

import cn.edu.shmtu.qhzj.mapper.course.knowledgegraph.GraphMapper;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.*;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.EdgeService;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.GraphService;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.NodeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GraphServiceImpl extends ServiceImpl<GraphMapper, Graph> implements GraphService {

    private final NodeService nodeService;
    private final EdgeService edgeService;

    @Autowired
    public GraphServiceImpl(NodeService nodeService, EdgeService edgeService) {
        this.nodeService = nodeService;
        this.edgeService = edgeService;
    }

    @Override
    public Graph getGraph(Integer courseId) {
        Graph graph = new Graph();
        graph.setNodes(nodeService.getNodesByCourseId(courseId));
        graph.setEdges(edgeService.getEdgesByCourseId(courseId));
        return graph;
    }
}