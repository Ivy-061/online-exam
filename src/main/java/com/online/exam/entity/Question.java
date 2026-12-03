package com.online.exam.entity;

import lombok.Data;

@Data
public class Question {
    private Long id;
    private Long courseId;
    private String type;//题目类型
    private String title;//题干
    private String options;//选项
    private String answer;//答案
    private Integer score;//分值
}
