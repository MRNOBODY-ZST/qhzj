package cn.edu.shmtu.qhzj.controller.course.knowledgegraph;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Graph;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.GraphService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/course/knowledgeGraph/graph")
public class GraphController {

    private final GraphService graphService;

    @Autowired
    public GraphController(GraphService graphService){
        this.graphService = graphService;
    }

    @PostMapping
    public Response<Graph> postGraph(@RequestParam String id) {
        return Response.success(ResponseCode.SUCCESS, "success", graphService.getGraph(id));
    }
}
