package cn.edu.shmtu.qhzj.controller.course.knowledgegraph;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Edge;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.EdgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/course/knowledgeGraph/edge")
public class EdgeController {

    private final EdgeService edgeService;

    @Autowired
    public EdgeController(EdgeService edgeService) {
        this.edgeService = edgeService;
    }

    @GetMapping
    public Response<Edge> getNode(@RequestParam String id) {
        return Response.success(ResponseCode.SUCCESS, "success", edgeService.getById(id));
    }

    @PostMapping
    public Response<Edge> postNode(@RequestBody Edge edge) {
        edgeService.save(edge);
        return Response.success(ResponseCode.SUCCESS, "success", edge);
    }

    @PatchMapping
    public Response<Edge> patchNode(@RequestBody Edge edge) {
        edgeService.updateById(edge);
        return Response.success(ResponseCode.SUCCESS, "success", edge);
    }
}
