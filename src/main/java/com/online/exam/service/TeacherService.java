package com.online.exam.service;

import com.online.exam.entity.Course;
import com.online.exam.entity.Teacher;

import java.util.List;

/**
 * 教师服务接口
 */
public interface TeacherService {
    //根据账号id查询教师信息
    Teacher getByAccountId(Long accountId);
    //修改教师信息
    void updateTeacher(Teacher teacher);
    //根据教师id查询所有课程
    List<Course> getCoursesByTeacherId(Long teacherId);
}
