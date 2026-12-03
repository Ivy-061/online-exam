package com.online.exam.mapper;

import com.online.exam.entity.Account;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AccountMapper {
    /**
     * 登录
     * @Param
     */
    Account findByUsernameAndPassword(@Param("username") String username,
                                      @Param("password") String password);
}
