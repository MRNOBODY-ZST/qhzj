package cn.edu.shmtu.qhzj.service.impl.course.knowledgegraph;

import cn.edu.shmtu.qhzj.mapper.course.knowledgegraph.NodeMapper;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Node;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.NodeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NodeServiceImpl extends ServiceImpl<NodeMapper, Node> implements NodeService {
    public List<Node> getNodesByCourseId(Integer courseId) {
        return lambdaQuery().eq(Node::getCourseId, courseId).list();
    }
}
