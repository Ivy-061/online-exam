package com.online.exam.service.impl;

import com.online.exam.common.BusinessException;
import com.online.exam.entity.Question;
import com.online.exam.mapper.QuestionMapper;
import com.online.exam.service.QuestionService;
import com.online.exam.vo.ExamQuestionVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {
    @Autowired
    private QuestionMapper questionMapper;



    @Override
    public List<Question> getQuestionsByCourseId(Long courseId) {
        return questionMapper.findByCourseId(courseId);
    }

    @Override
    public Question addQuestion(Question question) {
        if (question.getCourseId() == null) {
            throw new BusinessException("课程id不能为空");
        }
        questionMapper.insert(question);
            return question;

    }

    @Override
    public void update(Question question) {
        if(question.getId() == null){
            throw new BusinessException("题目id不能为空");
        }
        questionMapper.update(question);

    }

    @Override
    public void delete(Long id) {
        if(id == null){
            throw new BusinessException("题目id不能为空");
        }
        questionMapper.delete(id);
    }

    @Override
    public List<ExamQuestionVO> getExamQuestionsByCourseId(Long courseId) {
        return questionMapper.getExamQuestionsByCourseId(courseId);
    }
}