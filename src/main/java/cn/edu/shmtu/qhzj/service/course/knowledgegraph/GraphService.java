package cn.edu.shmtu.qhzj.service.course.knowledgegraph;

import cn.edu.shmtu.qhzj.pojo.course.knowledgegraph.*;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface GraphService extends IService<Graph> {
    public Graph getGraph(Integer courseId);
}
