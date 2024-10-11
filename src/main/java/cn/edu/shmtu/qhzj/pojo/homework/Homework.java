package cn.edu.shmtu.qhzj.pojo.homework;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Homework {
    private String id;
    private String courseId;
    private String title;
    private String type;
    private String submissionNum;
    private String resubmit;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private LocalDateTime endTime;
}
