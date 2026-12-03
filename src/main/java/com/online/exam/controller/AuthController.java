package com.online.exam.controller;


import com.online.exam.common.Result;
import com.online.exam.dto.LoginRequest;
import com.online.exam.service.AuthService;
import com.online.exam.vo.LoginVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {
    @Autowired
    private AuthService authService;

     /**
     * 登录接口：post/api/login
     * @RequestBody
     */
     @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginRequest request) {
         LoginVO loginVO = authService.login(request);
         return Result.success(loginVO);
     }
}
