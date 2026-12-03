package com.online.exam.service.impl;

import com.online.exam.common.BusinessException;
import com.online.exam.dto.LoginRequest;
import com.online.exam.entity.Account;
import com.online.exam.entity.Student;
import com.online.exam.entity.Teacher;
import com.online.exam.mapper.AccountMapper;
import com.online.exam.mapper.StudentMapper;
import com.online.exam.mapper.TeacherMapper;
import com.online.exam.service.AuthService;
import com.online.exam.vo.LoginVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private AccountMapper accountMapper;
    @Autowired
    private TeacherMapper teacherMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public LoginVO login(LoginRequest request) {
        //查account表是否有该用户
        Account account = accountMapper.findByUsernameAndPassword(
                request.getUsername(), request.getPassword());
        //如果没有该用户，抛出业务异常
        if (account == null) {
            throw new BusinessException("用户名或密码错误");
        }
        //根据角色查询用户信息
        LoginVO vo = new LoginVO();
        vo.setAccountId(account.getId());
        vo.setRole(account.getRole());
        //根据角色查询用户信息
        if ("teacher".equals(account.getRole())) {
            Teacher teacher = teacherMapper.findByAccountId(account.getId());
            if (teacher != null) {
                vo.setName(teacher.getName());
                vo.setUserId(teacher.getId());
            }
        } else if ("student".equals(account.getRole())) {
            Student student = studentMapper.findByAccountId(account.getId());
            if (student != null) {
                vo.setName(student.getName());
                vo.setUserId(student.getId());
            }
        }
        return vo;
    }
}
