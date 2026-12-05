package com.online.exam.controller;

import com.online.exam.common.Result;
import com.online.exam.entity.Student;
import com.online.exam.service.StudentService;
import com.online.exam.vo.StudentCourseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    @Autowired
    private StudentService studentService;
    //根据账号id查询学生信息
    @GetMapping("/student/account/{accountId}")
    public Result<Student> getStudentByAccountId(@PathVariable Long accountId) {
        Student student = studentService.getByAccountId(accountId);
        return Result.success(student);
    }
    //修改学生信息
    @PutMapping("/student")
    public Result<Boolean> updateStudent(@RequestBody Student student) {
        studentService.updateStudent(student);
        return Result.success(true);
    }
    //查询学生选课列表（附带考试状态：是否考过，最新成绩）
    @GetMapping("/student/{studentId}/courses")
    public Result<List<StudentCourseVO>> getSelectedCourses(@PathVariable Long studentId) {
        List<StudentCourseVO> list = studentService.getSelectedCourses(studentId);
        return Result.success(list);
    }
}
