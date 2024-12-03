package cn.edu.shmtu.qhzj.service.course.knowledgegraph;

import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Node;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.NodeStatistics;

import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface NodeService extends IService<Node> {
    public List<Node> getNodesByCourseId(String courseId);
    public Long getDifficultyStatistics(String courseId, String difficulty);
    public NodeStatistics getAllDifficultyStatistics(String courseId);
}
