package com.online.exam.service;

import com.online.exam.entity.Student;

public interface StudentService {

    //根据账号id查询学生信息
    Student getByAccountId(Long accountId);

    //修改学生信息
    void updateStudent(Student student);
}
