package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.entity.Student;
import com.online.exam.service.StudentService;
import com.online.exam.vo.StudentCourseVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "学生管理", description = "学生个人信息、选课列表相关接口")
@RestController
@RequestMapping("/api")
public class StudentController {
    @Autowired
    private StudentService studentService;
    //根据账号id查询学生信息
    @Operation(summary = "查询学生信息", description = "根据账号id查询学生个人信息")
    @GetMapping("/student/account/{accountId}")
    public Result<Student> getStudentByAccountId(@PathVariable Long accountId) {
        Student student = studentService.getByAccountId(accountId);
        return Result.success(student);
    }
    //修改学生信息
    @Operation(summary = "修改学生信息", description = "更新学生个人信息")
    @PutMapping("/student")
    public Result<Boolean> updateStudent(@RequestBody Student student) {
        studentService.updateStudent(student);
        return Result.success(true);
    }
    //查询学生选课列表（附带考试状态：是否考过，最新成绩）
    @Operation(summary = "查询学生选课列表", description = "查询学生已选课程，并附带每门课的考试状态（是否考过、最新成绩）")
    @GetMapping("/student/{studentId}/courses")
    public Result<List<StudentCourseVO>> getSelectedCourses(@PathVariable Long studentId) {
        List<StudentCourseVO> list = studentService.getSelectedCourses(studentId);
        return Result.success(list);
    }
}