package com.online.exam.vo;

import com.online.exam.entity.ExamRecord;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 考试记录VO
 * 额外字段：学生姓名，学号，课程名称
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class ExamRecordVO extends ExamRecord {
    private String studentName;
    private String studentNo;
    private String courseName;
}
