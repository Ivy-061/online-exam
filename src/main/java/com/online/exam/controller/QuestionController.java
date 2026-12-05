package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.entity.Question;
import com.online.exam.service.QuestionService;
import com.online.exam.vo.ExamQuestionVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    //查询某课程所有题目(含答案，教师端用)
    @GetMapping("/course/{courseId}/questions")
    public Result<List<Question>> getQuestionsByCourseId(@PathVariable Long courseId) {
        List<Question> list = questionService.getByCourseId(courseId);
        return Result.success(list);
    }
    //查询某课程不含答案的考试题目(学生端用)
    @GetMapping("/course/{courseId}/exam-questions")
    public Result<List<ExamQuestionVO>> getExamQuestionsByCourseId(@PathVariable Long courseId) {
        List<ExamQuestionVO> list = questionService.getExamQuestionsByCourseId(courseId);
        return Result.success(list);
    }



    //新增题目
    @PostMapping("/question")
    public Result<Question> addQuestion(@RequestBody Question question) {
        Question saved = questionService.addQuestion(question);
        return Result.success(saved);
    }

    //修改题目
    @PutMapping("/question")
    public Result<Boolean> updateQuestion(@RequestBody Question question) {
        questionService.update(question);
        return Result.success(true);
    }

    //删除题目
    @DeleteMapping("/question/{id}")
    public Result<Boolean> deleteQuestion(@PathVariable Long id) {
        questionService.delete(id);
        return Result.success(true);
    }
}
