package com.online.exam.vo;

import lombok.Data;
/*
 * 考试题目VO,给学生使用，不包含答案
 */
@Data
public class ExamQuestionVO {
    private Long id;
    private Long courseId;
    private String type;
    private String title;
    private String options;
    private Integer score;
}
