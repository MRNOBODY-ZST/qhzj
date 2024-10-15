package cn.edu.shmtu.qhzj.service.course.knowledgegraph;

import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.Edge;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface EdgeService extends IService<Edge> {
    public List<Edge> getEdgesByCourseId(Integer courseId);
}
