package com.online.exam.mapper;

import com.online.exam.entity.Teacher;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TeacherMapper {
    Teacher findByAccountId(@Param("accountId") Long accountId);

    void update(Teacher teacher);
}
