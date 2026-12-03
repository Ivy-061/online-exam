package com.online.exam.entity;

import lombok.Data;

@Data
public class Account {
    //主键，id
    private Long id;
    //用户名
    private String username;
    //密码
    private String password;
    //登录角色
    private String role;
}
