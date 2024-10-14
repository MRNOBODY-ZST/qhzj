package cn.edu.shmtu.qhzj.service.impl.course.knowledgegraph;

import cn.edu.shmtu.qhzj.mapper.course.knowledgegraph.EdgeMapper;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Edge;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.EdgeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EdgeServiceImpl extends ServiceImpl<EdgeMapper, Edge> implements EdgeService {
    public List<Edge> getEdgesByCourseId(Integer courseId) {
        return lambdaQuery().eq(Edge::getCourseId, courseId).list();
    }
}