package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.dto.ExamSubmitDTO;
import com.online.exam.service.ExamService;
import com.online.exam.vo.ExamSubmitVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ExamController {
    @Autowired
    private ExamService examService;

    @PostMapping("/exam/submit")
    public Result<ExamSubmitVO> submitExam(@RequestBody ExamSubmitDTO dto) {
        ExamSubmitVO vo = examService.submitExam(dto);
        return Result.success(vo);
    }
}
