package com.online.exam.service;

import com.online.exam.dto.ExamSubmitDTO;
import com.online.exam.vo.ExamSubmitVO;

public interface ExamService {
    //提交试卷，批改并且返回成绩
    ExamSubmitVO submitExam(ExamSubmitDTO dto);
}
