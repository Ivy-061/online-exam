package com.online.exam.service;

import com.online.exam.entity.Student;
import com.online.exam.vo.StudentCourseVO;

import java.util.List;

public interface StudentService {

    //根据账号id查询学生信息
    Student getByAccountId(Long accountId);

    //修改学生信息
    void updateStudent(Student student);
    //查询学生选课列表（附带考试状态：是否考过，最新成绩）
    List<StudentCourseVO> getSelectedCourses(Long studentId);
}
