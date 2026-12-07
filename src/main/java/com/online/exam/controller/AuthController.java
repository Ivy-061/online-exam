package com.online.exam.controller;


import com.online.exam.common.Result;
import com.online.exam.dto.LoginRequest;
import com.online.exam.service.AuthService;
import com.online.exam.vo.LoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "登录认证", description = "账号登录相关接口")
@RestController
@RequestMapping("/api")
public class AuthController {
    @Autowired
    private AuthService authService;

     /**
     * 登录接口：post/api/login
     */
     @Operation(summary = "用户登录", description = "根据用户名密码登录，返回账号id、角色、姓名、用户id")
     @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginRequest request) {
         LoginVO loginVO = authService.login(request);
         return Result.success(loginVO);
     }
}