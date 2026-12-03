package com.online.exam.service;

import com.online.exam.dto.LoginRequest;
import com.online.exam.vo.LoginVO;

public interface AuthService {
    LoginVO login(LoginRequest request);
}
