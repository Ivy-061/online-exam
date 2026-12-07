package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.entity.Course;
import com.online.exam.entity.Teacher;
import com.online.exam.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "教师管理", description = "教师个人信息、课程查询相关接口")
@RestController
@RequestMapping("/api")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @Operation(summary = "查询教师信息", description = "根据账号id查询教师个人信息")
    @GetMapping("/teacher/account/{accountId}")
    public Result<Teacher> getTeacherByAccountId(@PathVariable Long accountId) {
        Teacher teacher = teacherService.getByAccountId(accountId);
        return Result.success(teacher);
    }

    @Operation(summary = "修改教师信息", description = "更新教师个人信息")
    @PutMapping("/teacher")
    public Result<Boolean> updateTeacher(@RequestBody Teacher teacher) {
        teacherService.updateTeacher(teacher);
        return Result.success(true);
    }

    @Operation(summary = "查询教师课程", description = "查询某教师所教授的所有课程")
    @GetMapping("/teacher/{teacherId}/courses")
    public Result<List<Course>> getCourseByTeacherId(@PathVariable Long teacherId) {
        List<Course> courses = teacherService.getCoursesByTeacherId(teacherId);
        return Result.success(courses);
    }
}