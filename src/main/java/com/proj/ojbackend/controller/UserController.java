package com.proj.ojbackend.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.proj.ojbackend.annotation.AuthCheck;
import com.proj.ojbackend.common.BaseResponse;
import com.proj.ojbackend.common.DeleteRequest;
import com.proj.ojbackend.common.ResultUtils;
import com.proj.ojbackend.constant.UserConstant;
import com.proj.ojbackend.exception.ErrorCode;
import com.proj.ojbackend.exception.ThrowUtils;
import com.proj.ojbackend.model.dto.user.UserAddRequest;
import com.proj.ojbackend.model.dto.user.UserQueryRequest;
import com.proj.ojbackend.model.dto.user.UserRegisterRequest;
import com.proj.ojbackend.model.dto.user.UserUpdateRequest;
import com.proj.ojbackend.model.entity.User;
import com.proj.ojbackend.model.vo.LoginUserVO;
import com.proj.ojbackend.model.vo.UserVO;
import com.proj.ojbackend.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {

    @Resource
    private UserService userService;

    // region 登录相关

    /**
     * 用户注册
     *
     * @param userRegisterRequest 用户注册请求体
     * @return 用户ID
     */
    @PostMapping("/register")
    public BaseResponse<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        ThrowUtils.throwIf(userRegisterRequest == null, ErrorCode.PARAMS_ERROR, "参数不允许为空");
        String userAccount = userRegisterRequest.getUserAccount();
        String userPassword = userRegisterRequest.getUserPassword();
        String checkPassword = userRegisterRequest.getCheckPassword();
        ThrowUtils.throwIf(!userPassword.equals(checkPassword), ErrorCode.PARAMS_ERROR, "两次密码不一致");
        long userId = userService.userRegister(userAccount, userPassword, checkPassword);
        return ResultUtils.success(userId);
    }

    /**
     * 用户登录
     *
     * @param userRegisterRequest 用户登录请求体
     * @param httpServletRequest  HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return 脱敏用户信息
     */
    @PostMapping("/login")
    public BaseResponse<LoginUserVO> userLogin(@RequestBody UserRegisterRequest userRegisterRequest, HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(userRegisterRequest == null, ErrorCode.PARAMS_ERROR, "参数不允许为空");
        String userAccount = userRegisterRequest.getUserAccount();
        String userPassword = userRegisterRequest.getUserPassword();
        LoginUserVO loginUserVO = userService.userLogin(userAccount, userPassword, httpServletRequest);
        return ResultUtils.success(loginUserVO);
    }


    /**
     * 获取当前登录用户
     *
     * @param request HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return User 返回当前登录的用户对象，如果用户未登录则可能返回null
     */
    @PostMapping("/get/login")
    public BaseResponse<User> getLoginUser(HttpServletRequest request) {
        User user = userService.getLoginUser(request);
        return ResultUtils.success(user);
    }

    /**
     * 用户注销
     *
     * @param request HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return true
     */
    @PostMapping("/logout")
    public BaseResponse<Boolean> userLogout(HttpServletRequest request) {
        ThrowUtils.throwIf(request == null, ErrorCode.PARAMS_ERROR, "参数不允许为空");
        boolean result = userService.userLogout(request);
        return ResultUtils.success(result);
    }

    // endregion

    // region 增删改查

    /**
     * 新增用户
     *
     * @param userAddRequest     新增用户请求
     * @param httpServletRequest HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return 新增用户ID
     */
    @PostMapping("/add")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Long> addUser(UserAddRequest userAddRequest, HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(userAddRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        ThrowUtils.throwIf(httpServletRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        User user = new User();
        BeanUtil.copyProperties(userAddRequest, user);
        user.setUserPassword(userService.getEncryptPassword("12345678"));
        user.setUserName("user_" + RandomUtil.randomString(10));
        boolean saved = userService.save(user);
        ThrowUtils.throwIf(!saved, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(user.getId());
    }

    /**
     * 删除用户
     *
     * @param userDeleteRequest  删除用户请求
     * @param httpServletRequest HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return 删除成功
     */
    @PostMapping("/delete")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Boolean> deleteUser(DeleteRequest userDeleteRequest, HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(userDeleteRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        ThrowUtils.throwIf(httpServletRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        boolean removed = userService.removeById(userDeleteRequest.getId());
        ThrowUtils.throwIf(!removed, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(removed);
    }

    /**
     * 更新用户
     *
     * @param userUpdateRequest  更新用户请求
     * @param httpServletRequest HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return 更新成功
     */
    @PostMapping("/update")
    public BaseResponse<Boolean> updateUser(UserUpdateRequest userUpdateRequest, HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(userUpdateRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        ThrowUtils.throwIf(httpServletRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        User user = new User();
        BeanUtil.copyProperties(userUpdateRequest, user);
        boolean updated = userService.updateById(user);
        ThrowUtils.throwIf(!updated, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(updated);
    }

    /**
     * 根据用户ID获取用户信息的接口
     *
     * @param id                 用户ID
     * @param httpServletRequest HTTP请求对象
     * @return 返回包含用户信息的BaseResponse对象
     */
    @GetMapping("/get")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<User> getUserById(Long id, HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(id == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        ThrowUtils.throwIf(httpServletRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        User user = userService.getById(id);
        ThrowUtils.throwIf(user == null, ErrorCode.NOT_FOUND_ERROR);
        return ResultUtils.success(user);
    }

    /**
     * 根据用户ID获取用户视图对象(UserVO)
     *
     * @param id                 用户ID
     * @param httpServletRequest HTTP请求对象，用于获取请求相关信息
     * @return BaseResponse<UserVO> 包含用户视图对象的响应结果
     */
    @GetMapping("/get/vo")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<UserVO> getUserVOById(long id, HttpServletRequest httpServletRequest) {
        BaseResponse<User> response = getUserById(id, httpServletRequest);
        User user = response.getData();
        return ResultUtils.success(userService.getUserVO(user));
    }

    /**
     * 分页获取用户列表
     *
     * @param userQueryRequest   查询用户请求
     * @param httpServletRequest HTTP请求对象，用于获取请求相关信息
     * @return 用户列表
     */
    @PostMapping("/list/page")
    public BaseResponse<Page<User>> listUserByPage(@RequestBody UserQueryRequest userQueryRequest, HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(userQueryRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        ThrowUtils.throwIf(httpServletRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        long current = userQueryRequest.getCurrent();
        long size = userQueryRequest.getPageSize();
        Page<User> userPage = userService.page(new Page<>(current, size), userService.getQueryWrapper(userQueryRequest));
        return ResultUtils.success(userPage);

    }

    /**
     * 分页获取用户封装列表
     *
     * @param userQueryRequest 查询用户请求
     * @return 用户列表
     */
    @PostMapping("/list/page/vo")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Page<UserVO>> listUserVOByPage(@RequestBody UserQueryRequest userQueryRequest) {
        ThrowUtils.throwIf(userQueryRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        int current = userQueryRequest.getCurrent();
        int pageSize = userQueryRequest.getPageSize();
        Page<User> userPage = userService.page(new Page<>(current, pageSize),
                userService.getQueryWrapper(userQueryRequest));
        Page<UserVO> userVOPage = new Page<>(current, pageSize, userPage.getTotal());
        List<UserVO> userVOList = userService.getUserVOList(userPage.getRecords());
        userVOPage.setRecords(userVOList);
        return ResultUtils.success(userVOPage);
    }

    /**
     * 更新当前登录用户
     *
     * @param userUpdateRequest  更新用户请求
     * @param httpServletRequest HttpServletRequest对象，包含当前HTTP请求的所有信息
     * @return 更新成功
     */
    @PostMapping
    public BaseResponse<Boolean> updateMyUser(@RequestBody UserUpdateRequest userUpdateRequest, HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(userUpdateRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        ThrowUtils.throwIf(httpServletRequest == null, ErrorCode.PARAMS_ERROR, "参数有误，请重试");
        User loginUser = userService.getLoginUser(httpServletRequest);
        User user = new User();
        BeanUtil.copyProperties(userUpdateRequest, user);
        user.setId(loginUser.getId());
        boolean updated = userService.updateById(user);
        ThrowUtils.throwIf(!updated, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(updated);
    }
    // endregion

}
