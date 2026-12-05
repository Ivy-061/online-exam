package com.online.exam.mapper;

import com.online.exam.entity.Course;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
@Mapper
public interface CourseMapper {
    List<Course> findByTeacherId(@Param("teacherId") Long teacherId);

    List<Course> findCoursesByStudentId(@Param("studentId") Long studentId);
}
