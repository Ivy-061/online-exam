package com.online.exam.service;

import com.online.exam.entity.Question;

import java.util.List;

public interface QuestionService {

    List<Question> getByCourseId(Long courseId);

    Question addQuestion(Question question);

    void update(Question question);

    void delete(Long id);
}
