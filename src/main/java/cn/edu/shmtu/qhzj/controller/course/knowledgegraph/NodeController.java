package cn.edu.shmtu.qhzj.controller.course.knowledgegraph;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Node;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.NodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course/knowledgeGraph/node")
public class NodeController {

    private final NodeService nodeService;

    @Autowired
    private NodeController(NodeService nodeService) {
        this.nodeService = nodeService;
    }

    @GetMapping
    public Response<Node> getNode(@RequestParam Integer id) {
        return Response.success(ResponseCode.SUCCESS, "success", nodeService.getById(id));
    }

    @PostMapping
    public Response<Node> postNode(@RequestBody Node node) {
        nodeService.save(node);
        return Response.success(ResponseCode.SUCCESS, "success", node);
    }

    @PatchMapping
    public Response<Node> patchNode(@RequestBody Node node) {
        nodeService.updateById(node);
        return Response.success(ResponseCode.SUCCESS, "success", node);
    }
}
