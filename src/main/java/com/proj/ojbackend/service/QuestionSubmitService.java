package com.proj.ojbackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.proj.ojbackend.model.dto.questionsubmit.QuestionSubmitAddRequest;
import com.proj.ojbackend.model.dto.questionsubmit.QuestionSubmitQueryRequest;
import com.proj.ojbackend.model.entity.QuestionSubmit;
import com.baomidou.mybatisplus.extension.service.IService;
import com.proj.ojbackend.model.entity.User;
import com.proj.ojbackend.model.vo.QuestionSubmitVO;

/**
 * @author xl
 * @description 针对表【question_submit(题目提交)】的数据库操作Service
 * @createDate 2025-10-14 21:40:06
 */
public interface QuestionSubmitService extends IService<QuestionSubmit> {
    /**
     * 题目提交方法
     * 处理用户提交题目的业务逻辑
     *
     * @param questionSubmitAddRequest 题目提交信息请求对象，包含题目提交的相关数据
     * @param loginUser                当前登录用户信息
     * @return 返回提交记录的ID，用于后续查询和管理
     */
    long doQuestionSubmit(QuestionSubmitAddRequest questionSubmitAddRequest, User loginUser);

    /**
     * 获取查询条件构造器
     * 根据查询请求对象构建数据库查询条件
     *
     * @param questionSubmitQueryRequest 题目提交查询请求对象，包含查询条件参数
     * @return 返回QueryWrapper对象，用于构建数据库查询条件
     */
    QueryWrapper<QuestionSubmit> getQueryWrapper(QuestionSubmitQueryRequest questionSubmitQueryRequest);

    /**
     * 获取题目封装
     *
     * @param questionSubmit 题目提交对象
     * @param loginUser      当前登录用户信息
     * @return 返回题目提交脱敏对象
     */
    QuestionSubmitVO getQuestionSubmitVO(QuestionSubmit questionSubmit, User loginUser);

    /**
     * 分页获取题目封装
     *
     * @param questionSubmitPage 题目提交分页对象
     * @param loginUser          当前登录用户信息
     * @return 返回题目提交分页对象，包含题目提交脱敏对象
     */
    Page<QuestionSubmitVO> getQuestionSubmitVOPage(Page<QuestionSubmit> questionSubmitPage, User loginUser);


}
