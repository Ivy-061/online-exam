package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.service.ExamRecordService;
import com.online.exam.vo.ExamRecordVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 考试记录接口
 */
@RestController
@RequestMapping("/api")
public class ExamRecordController {
    @Autowired
    private ExamRecordService examRecordService;

    //查询所有考试记录（联表带学生姓名学号课程名）
    @GetMapping("/teacher/exam-records")
    public Result<List<ExamRecordVO>> getAllExamRecords() {
        List<ExamRecordVO> examRecords = examRecordService.getAllExamRecords();
        return Result.success(examRecords);
    }

    //查询某学生某课程的考试历史（联表带学生姓名学号课程名）
    @GetMapping("/teacher/exam-records/student/{studentId}")
    public Result<List<ExamRecordVO>> getExamHistory(
            @PathVariable Long studentId,
            @RequestParam Long courseId) {
        List<ExamRecordVO> list = examRecordService.getExamHistory(studentId, courseId);
        return Result.success(list);
    }
}
