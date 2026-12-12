package com.online.exam.entity;

import lombok.Data;

@Data
public class Teacher {
    private Long id;
    private Long accountId;
    private String name;
    private String gender;
    private String phone;
    private String teacherNo;
    private String college;
}