package com.online.exam.vo;

import com.online.exam.entity.Course;
import lombok.Data;

/*
 * 学生课程VO，附带考试状态
 */
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=true)//比较时包含父类的equals方法
public class StudentCourseVO extends Course {
    private Boolean hasExam;//是否已经考过
    private Integer latestScore;
}
