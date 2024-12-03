package cn.edu.shmtu.qhzj.pojo.course.knowledgegraph;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class NodeStatistics {
    private Long easyStatistics;
    private Long mediumStatistics;
    private Long hardStatistics;

}