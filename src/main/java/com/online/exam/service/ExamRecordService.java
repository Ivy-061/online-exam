package com.online.exam.service;

import com.online.exam.entity.ExamRecord;
import com.online.exam.vo.ExamRecordVO;

import java.util.List;

/*
 * 考试记录服务接口
 */
public interface ExamRecordService {
    //查询所有考试记录（联表带学生姓名学号课程名）
    List<ExamRecordVO> getAllExamRecords();
    //查询某学生某课程的考试历史（联表带学生姓名学号课程名）
    List<ExamRecordVO> getExamHistory(Long studentId, Long courseId);
}