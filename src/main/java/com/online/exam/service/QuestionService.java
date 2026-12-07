package com.online.exam.service;

import com.online.exam.entity.Question;
import com.online.exam.vo.ExamQuestionVO;

import java.util.List;

public interface QuestionService {

    Question addQuestion(Question question);

    void update(Question question);

    void delete(Long id);
    //查询某课程不含答案的考试题目
    List<ExamQuestionVO> getExamQuestionsByCourseId(Long courseId);
    //查询某课程所有题目(含答案)
    List<Question> getQuestionsByCourseId(Long courseId);
}
