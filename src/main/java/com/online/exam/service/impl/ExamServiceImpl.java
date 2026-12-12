package com.online.exam.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.online.exam.dto.ExamSubmitDTO;
import com.online.exam.entity.ExamRecord;
import com.online.exam.entity.Question;
import com.online.exam.mapper.ExamRecordMapper;
import com.online.exam.mapper.QuestionMapper;
import com.online.exam.service.ExamService;
import com.online.exam.vo.ExamSubmitVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class ExamServiceImpl implements ExamService {
    @Autowired
    private QuestionMapper questionMapper;

    @Autowired
    private ExamRecordMapper examRecordMapper;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public ExamSubmitVO submitExam(ExamSubmitDTO dto) {
        //查询这门课所有题目
        List<Question> questions = questionMapper.findByCourseId(dto.getCourseId());
        if(questions.isEmpty()){
            throw new IllegalArgumentException("该课程没有题目");
        }
        //逐个题目判分
        int  score = 0;
        int totalScore = 0;
        for(Question q : questions){
            totalScore += q.getScore();

            String studentAnswer = dto.getAnswers().get(String.valueOf(q.getId()));

            if(sameAnswer(studentAnswer, q.getAnswer())){
                score += q.getScore();
            }
        }
        //组装考试记录
        ExamRecord record = new ExamRecord();
        record.setStudentId(dto.getStudentId());
        record.setScore(score);
        record.setCourseId(dto.getCourseId());
        record.setExamTime(LocalDateTime.now());

        try{
            record.setStudentAnswers(objectMapper.writeValueAsString(dto.getAnswers()));
        } catch(JsonProcessingException e){
            record.setStudentAnswers("{}");
        }
        examRecordMapper.insertExamRecord(record);
        //返回成绩
        ExamSubmitVO vo = new ExamSubmitVO();
        vo.setScore(score);
        vo.setTotalScore(totalScore);
        return vo;
    }


    private boolean sameAnswer(String studentAnswer, String correctAnswer) {
        if (studentAnswer == null && correctAnswer == null) return true;
        if (studentAnswer == null || correctAnswer == null) return false;

        List<String> AnswerStudent = new ArrayList<>(Arrays.asList(studentAnswer.split(",")));
        List<String> AnswerCorrect = new ArrayList<>(Arrays.asList(correctAnswer.split(",")));

        AnswerStudent.replaceAll(String::trim);
        AnswerCorrect.replaceAll(String::trim);
        Collections.sort(AnswerStudent);
        Collections.sort(AnswerCorrect);

        return AnswerStudent.equals(AnswerCorrect);
    }
}
