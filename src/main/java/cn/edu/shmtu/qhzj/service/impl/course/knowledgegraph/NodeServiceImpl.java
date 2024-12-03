package cn.edu.shmtu.qhzj.service.impl.course.knowledgegraph;

import cn.edu.shmtu.qhzj.mapper.course.knowledgegraph.NodeMapper;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Node;
import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.NodeStatistics;
import cn.edu.shmtu.qhzj.service.course.knowledgegraph.NodeService;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class NodeServiceImpl extends ServiceImpl<NodeMapper, Node> implements NodeService {

    @Autowired
    private NodeMapper NodeMapper;

    public List<Node> getNodesByCourseId(String courseId) {
        return lambdaQuery().eq(Node::getCourseId, courseId).list();
    }


    public Long getDifficultyStatistics(String courseId, String difficulty){

        return lambdaQuery()
                .eq(Node::getCourseId, courseId)
                .eq(Node::getDifficulty, difficulty)
                .count();
        
    } 

    public NodeStatistics getAllDifficultyStatistics(String courseId) {
        return new NodeStatistics(
                getDifficultyStatistics(courseId, "易"),
                getDifficultyStatistics(courseId, "中"),
                getDifficultyStatistics(courseId, "难")
        );
    }

}
