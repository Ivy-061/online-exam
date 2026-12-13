package com.online.exam.mapper;

import com.online.exam.entity.ExamRecord;
import com.online.exam.vo.ExamRecordVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ExamRecordMapper {
    List<ExamRecordVO> getAllExamRecords(@Param("teacherId") Long teacherId);
    List<ExamRecordVO> getExamHistory(@Param("studentId") Long studentId,
                                      @Param("courseId") Long courseId);

    ExamRecord findLatestCourse(@Param("studentId") Long studentId,
                                @Param("courseId") Long courseId);

    //插入考试记录
    void insertExamRecord(ExamRecord examRecord);
}