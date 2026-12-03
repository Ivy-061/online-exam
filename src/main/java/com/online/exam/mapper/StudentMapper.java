package com.online.exam.mapper;

import com.online.exam.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface StudentMapper {
    Student findByAccountId(@Param("accountId") Long accountId);
    void  updateStudent(Student student);
}
