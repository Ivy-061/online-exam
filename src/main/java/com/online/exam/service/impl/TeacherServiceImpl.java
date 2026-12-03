package com.online.exam.service.impl;

import com.online.exam.common.BusinessException;
import com.online.exam.entity.Course;
import com.online.exam.entity.Teacher;
import com.online.exam.mapper.CourseMapper;
import com.online.exam.mapper.TeacherMapper;
import com.online.exam.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 教师服务实现类
 */
@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public Teacher getByAccountId(Long accountId) {
        Teacher teacher = teacherMapper.findByAccountId(accountId);
        if (teacher == null) {
            throw new BusinessException("教师不存在");
        }
        return teacher;
    }

    @Override
    public void updateTeacher(Teacher teacher) {
        if (teacher.getId() == null) {
            throw new BusinessException("教师id不能为空");
        }
        teacherMapper.update(teacher);
    }

    @Override
    public List<Course> getCoursesByTeacherId(Long teacherId) {
        return courseMapper.findByTeacherId(teacherId);
    }
}
