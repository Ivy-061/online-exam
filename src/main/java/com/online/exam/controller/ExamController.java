package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.dto.ExamSubmitDTO;
import com.online.exam.service.ExamService;
import com.online.exam.vo.ExamSubmitVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "考试管理", description = "学生交卷、后端自动判分相关接口")
@RestController
@RequestMapping("/api")
public class ExamController {
    @Autowired
    private ExamService examService;

    @Operation(summary = "提交试卷", description = "学生提交答案，后端逐题判分（多选忽略选项顺序），考试记录入库，返回得分和总分")
    @PostMapping("/exam/submit")
    public Result<ExamSubmitVO> submitExam(@RequestBody ExamSubmitDTO dto) {
        ExamSubmitVO vo = examService.submitExam(dto);
        return Result.success(vo);
    }
}