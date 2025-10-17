package com.proj.ojbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.proj.ojbackend.model.dto.questionsubmit.QuestionSubmitAddRequest;
import com.proj.ojbackend.model.dto.questionsubmit.QuestionSubmitQueryRequest;
import com.proj.ojbackend.model.entity.QuestionSubmit;
import com.proj.ojbackend.model.entity.User;
import com.proj.ojbackend.model.vo.QuestionSubmitVO;
import com.proj.ojbackend.service.QuestionSubmitService;
import com.proj.ojbackend.mapper.QuestionSubmitMapper;
import org.springframework.stereotype.Service;

/**
* @author xl
* @description 针对表【question_submit(题目提交)】的数据库操作Service实现
* @createDate 2025-10-14 21:40:06
*/
@Service
public class QuestionSubmitServiceImpl extends ServiceImpl<QuestionSubmitMapper, QuestionSubmit>
    implements QuestionSubmitService{

    @Override
    public long doQuestionSubmit(QuestionSubmitAddRequest questionSubmitAddRequest, User loginUser) {
        return 0;
    }

    @Override
    public QueryWrapper<QuestionSubmit> getQueryWrapper(QuestionSubmitQueryRequest questionSubmitQueryRequest) {
        return null;
    }

    @Override
    public QuestionSubmitVO getQuestionSubmitVO(QuestionSubmit questionSubmit, User loginUser) {
        return null;
    }

    @Override
    public Page<QuestionSubmitVO> getQuestionSubmitVOPage(Page<QuestionSubmit> questionSubmitPage, User loginUser) {
        return null;
    }
}




