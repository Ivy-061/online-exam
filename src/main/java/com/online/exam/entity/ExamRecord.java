package com.online.exam.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExamRecord {
    private Long id;
    private Long studentId;
    private Long courseId;
    private String studentAnswers;//学生答案
    private Integer score;//成绩
    private LocalDateTime examTime;//考试时间
}
