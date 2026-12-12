package com.online.exam.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI / knife4j 文档基础信息配置
 */
@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI onlineExamOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("在线考试系统接口文档")
                        .description("在线考试系统后端接口文档，覆盖教师端、学生端全部接口")
                        .version("v1.0.0"));
    }
}