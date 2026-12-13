package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.service.ExamRecordService;
import com.online.exam.vo.ExamRecordVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 考试记录接口
 */
@Tag(name = "考试记录", description = "教师查看考试情况、学生考试历史相关接口")
@RestController
@RequestMapping("/api")
public class ExamRecordController {
    @Autowired
    private ExamRecordService examRecordService;

    //查询当前教师所授课程的考试记录
    @Operation(summary = "查询当前教师的考试记录", description = "查询指定教师所教授课程的全部考试记录，联表带出学生姓名、学号、课程名")
    @GetMapping("/teacher/exam-records")
    public Result<List<ExamRecordVO>> getAllExamRecords(@RequestParam Long teacherId) {
        List<ExamRecordVO> examRecords = examRecordService.getAllExamRecords(teacherId);
        return Result.success(examRecords);
    }

    //查询某学生某课程的考试历史（联表带学生姓名学号课程名）
    @Operation(summary = "查询某学生某课程考试历史", description = "查询指定学生在指定课程的历次考试记录，按时间倒序")
    @GetMapping("/teacher/exam-records/student/{studentId}")
    public Result<List<ExamRecordVO>> getExamHistory(
            @PathVariable Long studentId,
            @RequestParam Long courseId) {
        List<ExamRecordVO> list = examRecordService.getExamHistory(studentId, courseId);
        return Result.success(list);
    }
}