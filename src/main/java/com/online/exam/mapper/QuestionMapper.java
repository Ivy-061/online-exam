package com.online.exam.mapper;

import com.online.exam.entity.Question;
import com.online.exam.vo.ExamQuestionVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface QuestionMapper {
    List<Question> findByCourseId(Long courseId);

    void insert(Question question);

    void update(Question question);

    void delete(Long id);

    //查询不含答案的题目
    List<ExamQuestionVO> getExamQuestionsByCourseId(Long courseId);
}
