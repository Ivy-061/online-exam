package com.online.exam.service;

import com.online.exam.entity.ExamRecord;
import com.online.exam.vo.ExamRecordVO;

import java.util.List;

/*
 * 考试记录服务接口
 */
public interface ExamRecordService {
    //查询当前教师所授课程的考试记录
    List<ExamRecordVO> getAllExamRecords(Long teacherId);
    //查询某学生某课程的考试历史
    List<ExamRecordVO> getExamHistory(Long studentId, Long courseId);
}