package cn.edu.shmtu.qhzj.controller.course;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.*;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/course/knowledgeGraph")
public class KnowledgeGraphController {

    private final GraphService knowledgeGraphService;
    private final NodeService nodeService;
    private final EdgeService edgeService;
    private final LearningCenterService learningCenterService;
    private final UserProgressService userProgressService;

    @Autowired
    private KnowledgeGraphController(GraphService knowledgeGraphService, NodeService nodeService, EdgeService edgeService, LearningCenterService learningCenterService, UserProgressService userProgressService) {
        this.knowledgeGraphService = knowledgeGraphService;
        this.nodeService = nodeService;
        this.edgeService = edgeService;
        this.learningCenterService = learningCenterService;
        this.userProgressService = userProgressService;
    }

    @RestController
    @RequestMapping("/node")
    public class NodeController {
        @GetMapping
        public Response<Node> getNode(Integer nodeId) {
            return Response.success(ResponseCode.SUCCESS, "success", nodeService.getById(nodeId));
        }

        @PostMapping
        public Response<Node> postNode(Node node) {
            nodeService.save(node);
            return Response.success(ResponseCode.SUCCESS, "success", node);
        }

        @PatchMapping
        public Response<Node> patchNode(Node node) {
            nodeService.updateById(node);
            return Response.success(ResponseCode.SUCCESS, "success", node);
        }
    }

    @RestController
    @RequestMapping("/edge")
    public class EdgeController {
        @GetMapping
        public Response<Edge> getNode(Integer nodeId) {
            return Response.success(ResponseCode.SUCCESS, "success", edgeService.getById(nodeId));
        }

        @PostMapping
        public Response<Edge> postNode(Edge edge) {
            edgeService.save(edge);
            return Response.success(ResponseCode.SUCCESS, "success", edge);
        }

        @PatchMapping
        public Response<Edge> patchNode(Edge edge) {
            edgeService.updateById(edge);
            return Response.success(ResponseCode.SUCCESS, "success", edge);
        }
    }

    @RestController
    @RequestMapping("/graph")
    public class GraphController {
        @PostMapping
        public Response<Graph> postGraph(Integer courseId) {
            return Response.success(ResponseCode.SUCCESS, "success", knowledgeGraphService.getGraph(courseId));
        }
    }

    @RestController
    @RequestMapping("/learningCenter")
    public class LearningCenterController {
        @GetMapping
        public Response<LearningCenter> getNode(Integer nodeId) {
            return Response.success(ResponseCode.SUCCESS, "success", learningCenterService.getById(nodeId));
        }

        @PostMapping
        public Response<LearningCenter> postNode(LearningCenter learningCenter) {
            learningCenterService.save(learningCenter);
            return Response.success(ResponseCode.SUCCESS, "success", learningCenter);
        }

        @PatchMapping
        public Response<LearningCenter> patchNode(LearningCenter learningCenter) {
            learningCenterService.updateById(learningCenter);
            return Response.success(ResponseCode.SUCCESS, "success", learningCenter);
        }
    }

    @RestController
    @RequestMapping("/userProgress")
    public class UserProgressController {
        @GetMapping
        public Response<UserProgress> getNode(Integer nodeId) {
            return Response.success(ResponseCode.SUCCESS, "success", userProgressService.getById(nodeId));
        }

        @PostMapping
        public Response<UserProgress> postNode(UserProgress userProgress) {
            userProgressService.save(userProgress);
            return Response.success(ResponseCode.SUCCESS, "success", userProgress);
        }

        @PatchMapping
        public Response<UserProgress> patchNode(UserProgress userProgress) {
            userProgressService.updateById(userProgress);
            return Response.success(ResponseCode.SUCCESS, "success", userProgress);
        }
    }
}
