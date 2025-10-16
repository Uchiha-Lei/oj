package com.proj.ojbackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.proj.ojbackend.model.entity.Question;
import com.proj.ojbackend.service.QuestionService;
import com.proj.ojbackend.mapper.QuestionMapper;
import org.springframework.stereotype.Service;

/**
* @author xl
* @description 针对表【question(题目)】的数据库操作Service实现
* @createDate 2025-10-14 21:39:15
*/
@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question>
    implements QuestionService{

}




