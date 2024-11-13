package cn.edu.shmtu.qhzj.controller.course.knowledgegraph;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Node;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.NodeStatistics;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.NodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

        
        return Response.success(ResponseCode.SUCCESS, "success",nodeService.getById(id) );
    }

    @GetMapping(value = "/difficulty/{courseId}")
    public Response<NodeStatistics > getNodeDifficulties(@PathVariable String courseId) {
        // 调用 nodeService 获取难度统计信息
        NodeStatistics  NodeStatistics  = nodeService.getAllDifficultyStatistics(courseId);


        // 返回统计信息的封装响应
        return Response.success(ResponseCode.SUCCESS, "success", NodeStatistics );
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
