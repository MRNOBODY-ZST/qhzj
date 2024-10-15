package cn.edu.shmtu.qhzj.pojo.course.knowledgegraph;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Graph {
    private List<Node> nodes;
    private List<Edge> edges;
}
