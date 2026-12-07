package com.online.exam.controller;

import com.online.exam.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "系统公共", description = "健康探测等公共接口")
@RestController
@RequestMapping("/api")
public class CommonController {
    @Operation(summary = "健康探测", description = "前端用于探测后端是否在线，返回 pong")
    @GetMapping("/ping")
    public Result<String> ping(){
        return Result.success("pong");
    }
}