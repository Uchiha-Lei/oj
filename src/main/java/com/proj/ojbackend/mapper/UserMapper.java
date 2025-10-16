package com.proj.ojbackend.mapper;

import com.proj.ojbackend.model.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author xl
* @description 针对表【user(用户)】的数据库操作Mapper
* @createDate 2025-10-14 22:14:29
* @Entity com.proj.ojbackend.model.entity.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {

}




