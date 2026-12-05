package com.online.exam.service;

import com.online.exam.entity.Question;
import com.online.exam.vo.ExamQuestionVO;

import java.util.List;

public interface QuestionService {

    List<Question> getByCourseId(Long courseId);

    Question addQuestion(Question question);

    void update(Question question);

    void delete(Long id);
    //查询某课程不含答案的考试题目
    List<ExamQuestionVO> getExamQuestionsByCourseId(Long courseId);
}
