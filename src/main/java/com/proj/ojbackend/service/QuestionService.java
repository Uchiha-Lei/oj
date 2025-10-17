package com.proj.ojbackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.proj.ojbackend.model.dto.question.QuestionQueryRequest;
import com.proj.ojbackend.model.entity.Question;
import com.baomidou.mybatisplus.extension.service.IService;
import com.proj.ojbackend.model.vo.QuestionVO;

import javax.servlet.http.HttpServletRequest;

/**
 * @author xl
 * @description 针对表【question(题目)】的数据库操作Service
 * @createDate 2025-10-14 21:39:15
 */
public interface QuestionService extends IService<Question> {
    /**
     * 校验方法
     * 用于对问题(question)进行有效性验证
     *
     * @param question 需要校验的问题对象
     * @param add      是否为新增操作的标志，true表示新增，false表示更新
     */
    void validQuestion(Question question, boolean add);

    /**
     * 获取查询条件
     * 根据查询请求参数构建查询条件包装器
     *
     * @param questionQueryRequest 查询请求对象，包含查询条件
     * @return QueryWrapper<Question> 返回构建好的查询条件包装器
     */
    QueryWrapper<Question> getQueryWrapper(QuestionQueryRequest questionQueryRequest);

    /**
     * 获取题目封装
     * 将题目对象转换为视图对象(VO)，用于前端展示
     *
     * @param question 题目实体对象
     * @param request  HTTP请求对象，可用于获取请求相关信息
     * @return QuestionVO 返回封装后的题目视图对象
     */
    QuestionVO getQuestionVO(Question question, HttpServletRequest request);

    /**
     * 分页获取题目封装
     * 将分页查询结果中的题目对象转换为视图对象(VO)，用于前端展示
     *
     * @param questionPage 分页查询结果，包含题目实体对象列表
     * @param request      HTTP请求对象，可用于获取请求相关信息
     * @return Page<QuestionVO> 返回封装后的分页题目视图对象
     */
    Page<QuestionVO> getQuestionVOPage(Page<Question> questionPage, HttpServletRequest request);

}
