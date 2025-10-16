package com.proj.ojbackend.mapper;

import com.proj.ojbackend.model.entity.Question;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author xl
* @description 针对表【question(题目)】的数据库操作Mapper
* @createDate 2025-10-14 21:39:15
* @Entity com.proj.ojbackend.model.entity.Question
*/
@Mapper
public interface QuestionMapper extends BaseMapper<Question> {

}




