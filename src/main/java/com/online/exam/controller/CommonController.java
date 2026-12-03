package com.online.exam.controller;

import com.online.exam.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CommonController {
    @GetMapping("/ping")
    public Result<String> ping(){
        return Result.success("pong");
    }
}
