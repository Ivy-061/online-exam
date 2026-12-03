package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.entity.Course;
import com.online.exam.entity.Teacher;
import com.online.exam.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    //根据账号id查询教师信息
    @GetMapping("/teacher/account/{accountId}")
    public Result<Teacher> getTeacherByAccountId(@PathVariable Long accountId) {
        Teacher teacher = teacherService.getByAccountId(accountId);
        return Result.success(teacher);
    }

    //修改教师信息
    @PutMapping("/teacher")
    public Result<Boolean> updateTeacher(@RequestBody Teacher teacher) {
        teacherService.updateTeacher(teacher);
        return Result.success(true);
    }

    //查询某教师的所有课程
    @GetMapping("/teacher/{teacherId}/courses")
    public Result<List<Course>> getCourseByTeacherId(@PathVariable Long teacherId) {
        List<Course> courses = teacherService.getCoursesByTeacherId(teacherId);
        return Result.success(courses);
    }
}
