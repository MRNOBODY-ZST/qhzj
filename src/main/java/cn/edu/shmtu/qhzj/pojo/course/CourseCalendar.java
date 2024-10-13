package cn.edu.shmtu.qhzj.pojo.course;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseCalendar {
    private Integer id;
    private Integer courseId;
    private Integer weekNum;
    private Integer class_num;
    private Integer learningHours;
    private Integer teachingMethod;
    private String teachingActivities;
    private Boolean politicalEducation;
    private String referenceContent;
    private String queryPlace;
}
