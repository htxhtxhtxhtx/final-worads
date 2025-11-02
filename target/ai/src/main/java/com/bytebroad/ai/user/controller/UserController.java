/*
@(#) UserController.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.user.controller;

import com.bytebroad.ai.wordlearning.common.ApiResponse;
import com.bytebroad.ai.config.JwtUtil;
import com.bytebroad.ai.user.dto.*;
import com.bytebroad.ai.user.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 用户管理控制器
 * 统一返回结果使用 ApiResponse<T>
 * 保证前端响应格式统一
 */
@Slf4j
@RestController
@RequestMapping("/api/user")
@Api(tags = "用户管理")
@CrossOrigin(origins = "http://localhost:9528") // ✅ 允许前端跨域访问（开发端口9528）
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 用户注册
     */
    @PostMapping("/register")
    @ApiOperation(value = "用户注册", notes = "用户注册功能，通过邮箱和密码创建新用户账户")
    public ApiResponse<RegisterResponseDto> register(@RequestBody RegisterRequestDto registerRequestDto) {
        try {
            RegisterResponseDto responseDto = userService.register(registerRequestDto);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("用户注册异常", e);
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    @ApiOperation(value = "用户登录", notes = "通过邮箱和密码验证身份，并生成 JWT Token")
    public ApiResponse<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        try {
            LoginResponseDto responseDto = userService.login(loginRequestDto);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("用户登录异常", e);
            return ApiResponse.error("登录失败：" + e.getMessage());
        }
    }

    /**
     * 获取用户信息
     */
    @PostMapping("/getUserInfo")
    @ApiOperation(value = "查看个人信息", notes = "根据用户ID获取完整资料")
    public ApiResponse<GetUserInfoResponseDto> getUserInfo(@RequestBody GetUserInfoRequestDto getUserInfoRequestDto) {
        try {
            GetUserInfoResponseDto responseDto = userService.getUserInfo(getUserInfoRequestDto);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("获取用户信息异常", e);
            return ApiResponse.error("获取用户信息失败：" + e.getMessage());
        }
    }

    /**
     * 更新用户信息（昵称、邮箱、学习计划等）
     */
    @PostMapping("/updateUserInfo")
    @ApiOperation(value = "修改个人信息", notes = "根据用户ID修改昵称、邮箱、学习计划等个人资料")
    public ApiResponse<UpdateUserInfoResponseDto> updateUserInfo(@RequestBody UpdateUserInfoRequestDto updateUserInfoRequestDto) {
        try {
            UpdateUserInfoResponseDto responseDto = userService.updateUserInfo(updateUserInfoRequestDto);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("更新用户信息异常", e);
            return ApiResponse.error("更新用户信息失败：" + e.getMessage());
        }
    }

    /**
     * 上传用户头像
     */
    @PostMapping("/uploadAvatar")
    @ApiOperation(value = "上传用户头像", notes = "上传文件并更新数据库头像字段")
    public ApiResponse<UpdateUserInfoResponseDto> uploadAvatar(
            @RequestParam("file") MultipartFile file,
            @RequestParam("userId") String userId) {
        try {
            UpdateUserInfoResponseDto responseDto = userService.uploadAvatar(file, userId);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("上传头像异常", e);
            return ApiResponse.error("上传头像失败：" + e.getMessage());
        }
    }

    /**
     * 修改密码
     */
    @PostMapping("/changePassword")
    @ApiOperation(value = "修改密码", notes = "用户修改密码接口，需携带 Authorization token")
    public ApiResponse<UpdateUserInfoResponseDto> changePassword(
            @RequestHeader("Authorization") String token,
            @RequestBody ChangePasswordRequestDto dto) {
        try {
            UpdateUserInfoResponseDto responseDto = userService.changePassword(token, dto);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("修改密码异常", e);
            return ApiResponse.error("修改密码失败：" + e.getMessage());
        }
    }
}