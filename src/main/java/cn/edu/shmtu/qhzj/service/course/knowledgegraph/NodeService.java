package cn.edu.shmtu.qhzj.service.course.knowledgegraph;

import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Node;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface NodeService extends IService<Node> {
    public List<Node> getNodesByCourseId(Integer courseId);
}
