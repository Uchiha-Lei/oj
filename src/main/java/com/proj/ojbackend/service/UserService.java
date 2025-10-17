package com.proj.ojbackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.proj.ojbackend.model.dto.user.UserQueryRequest;
import com.proj.ojbackend.model.entity.User;
import com.proj.ojbackend.model.vo.LoginUserVO;
import com.proj.ojbackend.model.vo.UserVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author xl
 * @description 针对表【user(用户)】的数据库操作Service
 * @createDate 2025-10-14 21:32:55
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param userAccount   用户账户
     * @param userPassword  用户密码
     * @param checkPassword 校验密码
     * @return 新用户 id
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);

    /**
     * 用户登录
     *
     * @param userAccount  用户账户
     * @param userPassword 用户密码
     * @return 脱敏用户信息
     */
    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     * 获取当前登录用户
     *
     * @param request HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return 返回当前登录的用户对象
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 用户注销
     *
     * @param request HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return true
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * 加密密码
     *
     * @param userPassword 需要加密的密码
     * @return 加密后的密码
     */
    String getEncryptPassword(String userPassword);

    /**
     * 获取脱敏的已登录用户信息
     *
     * @param user 需要脱敏的用户
     * @return 脱敏后的用户信息
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * 根据User实体对象获取UserVO视图对象
     * UserVO (View Object)通常用于前端展示，可能包含与User实体不同的数据结构或字段
     *
     * @param user User实体对象，包含用户的基本信息
     * @return UserVO 视图对象，用于前端展示的用户信息
     */
    UserVO getUserVO(User user);

    /**
     * 根据用户列表获取用户视图对象列表
     * 该方法用于将User实体列表转换为UserVO视图对象列表，通常用于数据展示层
     *
     * @param userList 用户实体列表，包含完整的用户信息
     * @return UserVO视图对象列表，可能只包含需要展示的部分字段信息
     */
    List<UserVO> getUserVOList(List<User> userList);

    /**
     * 根据用户查询请求参数构建查询条件包装器
     *
     * @param userQueryRequest 用户查询请求对象，包含查询条件
     * @return 返回一个QueryWrapper对象，用于构建数据库查询条件
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);

    /**
     * 是否为管理员
     *
     * @param httpServletRequest HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return true表示是管理员，false表示不是管理员
     */
    boolean isAdmin(HttpServletRequest httpServletRequest);

    /**
     * 是否为管理员
     *
     * @param user HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return true表示是管理员，false表示不是管理员
     */
    boolean isAdmin(User user);

}
