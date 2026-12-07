package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.entity.Question;
import com.online.exam.service.QuestionService;
import com.online.exam.vo.ExamQuestionVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "题目管理", description = "课程题目的增删改查、学生取题相关接口")
@RestController
@RequestMapping("/api")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    //查询某课程所有题目(含答案，教师端用)
    @Operation(summary = "查询课程题目（含答案）", description = "教师端用，查询某课程所有题目，包含正确答案字段")
    @GetMapping("/course/{courseId}/questions")
    public Result<List<Question>> getQuestionsByCourseId(@PathVariable Long courseId) {
        List<Question> list = questionService.getQuestionsByCourseId(courseId);
        return Result.success(list);
    }
    //查询某课程不含答案的考试题目(学生端用)
    @Operation(summary = "查询考试题目（不含答案）", description = "学生端用，查询某课程考试题目，不返回正确答案，防止作弊")
    @GetMapping("/course/{courseId}/exam-questions")
    public Result<List<ExamQuestionVO>> getExamQuestionsByCourseId(@PathVariable Long courseId) {
        List<ExamQuestionVO> list = questionService.getExamQuestionsByCourseId(courseId);
        return Result.success(list);
    }



    //新增题目
    @Operation(summary = "新增题目", description = "为某课程新增一道题目，返回带自增id的题目对象")
    @PostMapping("/question")
    public Result<Question> addQuestion(@RequestBody Question question) {
        Question saved = questionService.addQuestion(question);
        return Result.success(saved);
    }

    //修改题目
    @Operation(summary = "修改题目", description = "根据题目id更新题目信息")
    @PutMapping("/question")
    public Result<Boolean> updateQuestion(@RequestBody Question question) {
        questionService.update(question);
        return Result.success(true);
    }

    //删除题目
    @Operation(summary = "删除题目", description = "根据题目id删除一道题目")
    @DeleteMapping("/question/{id}")
    public Result<Boolean> deleteQuestion(@PathVariable Long id) {
        questionService.delete(id);
        return Result.success(true);
    }
}