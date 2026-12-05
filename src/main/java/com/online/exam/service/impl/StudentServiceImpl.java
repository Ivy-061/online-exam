package com.online.exam.service.impl;

import com.online.exam.common.BusinessException;
import com.online.exam.entity.Course;
import com.online.exam.entity.ExamRecord;
import com.online.exam.entity.Student;
import com.online.exam.mapper.CourseMapper;
import com.online.exam.mapper.ExamRecordMapper;
import com.online.exam.mapper.StudentMapper;
import com.online.exam.service.StudentService;
import com.online.exam.vo.StudentCourseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private CourseMapper courseMapper;
    @Autowired
    private ExamRecordMapper examRecordMapper;

    @Override
    public Student getByAccountId(Long accountId) {
        Student student = studentMapper.findByAccountId(accountId);
        if(student == null){
            throw new BusinessException("学生信息不存在");
        }
        return student;
    }

    @Override
    public void updateStudent(Student student) {
        if(student.getId() == null){
            throw new BusinessException("学生信息不存在");
        }
        studentMapper.updateStudent(student);
    }

    @Override
    public List<StudentCourseVO> getSelectedCourses(Long studentId) {
        //查询学生选课列表（联表student_course+course）
        List<Course> courses = courseMapper.findCoursesByStudentId(studentId);
        List<StudentCourseVO> result = new ArrayList<>();
        //对于每一门课，查询最新一条考试记录，组装考试状态
        for(Course course : courses){
            StudentCourseVO vo = new StudentCourseVO();
            vo.setId(course.getId());
            vo.setName(course.getName());
            vo.setTeacherId(course.getTeacherId());
            //查询最新一条考试记录(按考试时间降序取第一条)
            ExamRecord latestRecord = examRecordMapper.findLatestCourse(studentId,course.getId());
            if(latestRecord != null){
                vo.setHasExam(true);
                vo.setLatestScore(latestRecord.getScore());
            }else{
                vo.setHasExam(false);
                vo.setLatestScore(null);
            }
            result.add(vo);
        }
        return result;
    }

}
