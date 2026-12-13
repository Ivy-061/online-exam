package com.online.exam.service.impl;

import com.online.exam.mapper.ExamRecordMapper;
import com.online.exam.service.ExamRecordService;
import com.online.exam.vo.ExamRecordVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamRecordServiceImpl implements ExamRecordService {
    @Autowired
    private ExamRecordMapper examRecordMapper;

    @Override
    public List<ExamRecordVO> getAllExamRecords(Long teacherId) {
        return examRecordMapper.getAllExamRecords(teacherId);
    }

    @Override
    public List<ExamRecordVO> getExamHistory(Long studentId, Long courseId) {
        return examRecordMapper.getExamHistory(studentId, courseId);
    }
}