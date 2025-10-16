package com.proj.ojbackend.mapper;

import com.proj.ojbackend.model.entity.QuestionSubmit;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author xl
* @description 针对表【question_submit(题目提交)】的数据库操作Mapper
* @createDate 2025-10-14 21:40:06
* @Entity com.proj.ojbackend.model.entity.QuestionSubmit
*/
@Mapper
public interface QuestionSubmitMapper extends BaseMapper<QuestionSubmit> {

}




