package cn.edu.shmtu.qhzj.pojo.homework;

import java.util.List;

import lombok.Data;



@Data
public class Questions {

    public enum QuestionType {
        SINGLE_CHOICE,   // 单选题
        MULTIPLE_CHOICE, // 多选题
        SHORT_ANSWER     // 简答题
    }
    
    private String questionText;
    private List<String> options;
    private String answer;
    private QuestionType questionType;
    
}
