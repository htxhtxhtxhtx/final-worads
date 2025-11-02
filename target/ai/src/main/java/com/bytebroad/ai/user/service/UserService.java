/*
@(#) UserService.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.user.service;

import com.bytebroad.ai.user.dto.*;
import org.springframework.web.multipart.MultipartFile;

public interface UserService {

    /**
     * 用户注册
     */
    RegisterResponseDto register(RegisterRequestDto registerRequestDto);

    /**
     * 用户登录
     */
    LoginResponseDto login(LoginRequestDto loginRequestDto);

    /**
     * 获取用户信息
     */
    GetUserInfoResponseDto getUserInfo(GetUserInfoRequestDto getUserInfoRequestDto);

    /**
     * 更新用户信息
     */
    UpdateUserInfoResponseDto updateUserInfo(UpdateUserInfoRequestDto updateUserInfoRequestDto);

    /**
     * 上传用户头像
     */
    UpdateUserInfoResponseDto uploadAvatar(MultipartFile file, String userId);

    /**
     * 修改密码（自动获取当前登录用户的 userId）
     *
     * @param token 用户登录后的 JWT Token
     * @param dto   包含旧密码和新密码的请求体
     * @return 更新结果
     */
    UpdateUserInfoResponseDto changePassword(String token, ChangePasswordRequestDto dto);


}