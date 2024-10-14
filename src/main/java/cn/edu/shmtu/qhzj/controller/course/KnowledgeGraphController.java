package cn.edu.shmtu.qhzj.controller.course;

import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Graph;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.GraphService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/course/knowledgeGraph")
public class KnowledgeGraphController {
    private final GraphService knowledgeGraphService;

    @Autowired
    private KnowledgeGraphController(GraphService knowledgeGraphService) {
        this.knowledgeGraphService = knowledgeGraphService;
    }

    @PostMapping("/all")
    public Graph postKnowledgeGraph(Integer courseId) {
        return knowledgeGraphService.getGraph(courseId);
    }
}
