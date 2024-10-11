package cn.edu.shmtu.qhzj.pojo.course;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    private String id;
    private String uuid;
    private String code;
    private String name;
    private String description;
    private String credit;
    private String department;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
