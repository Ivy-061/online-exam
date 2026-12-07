package com.online.exam.dto;

import lombok.Data;

import java.util.Map;

/**
 * 考试提交DTO(入参)
 */
@Data
public class ExamSubmitDTO {
    private Long  studentId;
    private Long courseId;
    private Map<String, String> answers;
}