package com.online.exam.service.impl;

import com.online.exam.common.BusinessException;
import com.online.exam.entity.Student;
import com.online.exam.mapper.StudentMapper;
import com.online.exam.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public Student getByAccountId(Long accountId) {
        Student student = studentMapper.findByAccountId(accountId);
        if(student == null){
            throw new BusinessException("学生信息不存在");
        }
        return student;
    }

    @Override
    public void updateStudent(Student student) {
        if(student.getId() == null){
            throw new BusinessException("学生信息不存在");
        }
        studentMapper.updateStudent(student);

    }
}
