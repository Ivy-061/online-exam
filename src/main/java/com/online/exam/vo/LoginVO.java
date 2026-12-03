package com.online.exam.vo;

import lombok.Data;

@Data
public class LoginVO {
    private Long accountId;
    private String role;
    private String name;
    private Long userId;
}
