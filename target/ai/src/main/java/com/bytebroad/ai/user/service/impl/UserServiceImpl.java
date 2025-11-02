///*
//@(#) UserServiceImpl.java
//@author lism
//@version 1.0.0-SNAPSHOT
//@copyright 润建股份有限公司
//@代工厂 000厂
//*/
//package com.bytebroad.ai.user.service.impl;
//
//import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.bytebroad.ai.persistence.entity.User;
//import com.bytebroad.ai.persistence.mapper.UserMapper;
//import com.bytebroad.ai.user.dto.*;
//import com.bytebroad.ai.user.service.UserService;
//import com.bytebroad.ai.config.JwtUtil;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.nio.file.StandardCopyOption;
//import java.util.List;
//
//@Slf4j
//@Service
//public class UserServiceImpl implements UserService {
//
//    @Autowired
//    private UserMapper userMapper;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    /** ---------------- 注册 ---------------- **/
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public RegisterResponseDto register(RegisterRequestDto registerRequestDto) {
//        if (registerRequestDto.getEmail() == null || registerRequestDto.getEmail().isEmpty()) {
//            throw new RuntimeException("邮箱不能为空");
//        }
//        if (registerRequestDto.getPassword() == null || registerRequestDto.getPassword().isEmpty()) {
//            throw new RuntimeException("密码不能为空");
//        }
//
//        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("email", registerRequestDto.getEmail());
//        if (userMapper.selectCount(queryWrapper) > 0) {
//            throw new RuntimeException("该邮箱已注册");
//        }
//
//        String encryptedPassword = encryptPassword(registerRequestDto.getPassword());
//        User user = new User();
//        user.setEmail(registerRequestDto.getEmail());
//        user.setPassword(encryptedPassword);
//        user.setLearningReminderSwitch(0L);
//        user.setUserRole("0");
//        userMapper.insert(user);
//
//        return RegisterResponseDto.builder()
//                .userId(user.getId())
//                .build();
//    }
//
//    /** ---------------- 登录 ---------------- **/
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
//        if (loginRequestDto.getEmail() == null || loginRequestDto.getEmail().isEmpty()) {
//            throw new RuntimeException("邮箱不能为空");
//        }
//        if (loginRequestDto.getPassword() == null || loginRequestDto.getPassword().isEmpty()) {
//            throw new RuntimeException("密码不能为空");
//        }
//
//        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("email", loginRequestDto.getEmail());
//        User user = userMapper.selectOne(queryWrapper);
//        if (user == null) {
//            throw new RuntimeException("邮箱未注册");
//        }
//
//        if (!checkPassword(loginRequestDto.getPassword(), user.getPassword())) {
//            throw new RuntimeException("密码错误");
//        }
//
//        // ✅ 使用 JwtUtil 生成标准 JWT Token
//        String token = jwtUtil.generateToken(user.getId());
//
//        log.info("用户 [{}] 登录成功，生成的 token: {}", user.getId(), token);
//
//        return LoginResponseDto.builder()
//                .success(true)
//                .token(token)
//                .userId(user.getId())
//                .username(user.getUsername())
//                .userRole(user.getUserRole())
//                .build();
//    }
//
//    /** ---------------- 获取用户信息 ---------------- **/
//    @Override
//    @Transactional(readOnly = true)
//    public GetUserInfoResponseDto getUserInfo(GetUserInfoRequestDto getUserInfoRequestDto) {
//        if (getUserInfoRequestDto.getUserId() == null || getUserInfoRequestDto.getUserId().isEmpty()) {
//            throw new RuntimeException("用户ID不能为空");
//        }
//
//        User user = userMapper.selectById(getUserInfoRequestDto.getUserId());
//        if (user == null) {
//            throw new RuntimeException("用户不存在");
//        }
//
//        return GetUserInfoResponseDto.builder()
//                .userId(user.getId())
//                .username(user.getUsername())
//                .account(user.getAccount())
//                .email(user.getEmail())
//                .avatarUrl(user.getAvatarUrl())
//                .currentThesaurusId(user.getCurrentThesaurusId())
//                .dailyNewWordGoal(user.getDailyNewWordGoal())
//                .learningReminderSwitch(user.getLearningReminderSwitch())
//                .reminderTime(user.getReminderTime())
//                .reminderMethod(user.getReminderMethod())
//                .build();
//    }
//
//    /** ---------------- 更新用户信息 ---------------- **/
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public UpdateUserInfoResponseDto updateUserInfo(UpdateUserInfoRequestDto dto) {
//        if (dto.getUserId() == null || dto.getUserId().isEmpty()) {
//            throw new RuntimeException("用户ID不能为空");
//        }
//
//        User existingUser = userMapper.selectById(dto.getUserId());
//        if (existingUser == null) {
//            throw new RuntimeException("用户不存在");
//        }
//
//        UpdateWrapper<User> wrapper = new UpdateWrapper<>();
//        wrapper.eq("id", dto.getUserId());
//        int setCount = 0;
//
//        if (dto.getUsername() != null) { wrapper.set("username", dto.getUsername()); setCount++; }
//        if (dto.getAccount() != null) { wrapper.set("account", dto.getAccount()); setCount++; }
//        if (dto.getPassword() != null) { wrapper.set("password", encryptPassword(dto.getPassword())); setCount++; }
//        if (dto.getAvatarUrl() != null) { wrapper.set("avatar_url", dto.getAvatarUrl()); setCount++; }
//        if (dto.getDailyNewWordGoal() != null) { wrapper.set("daily_new_word_goal", dto.getDailyNewWordGoal()); setCount++; }
//        if (dto.getLearningReminderSwitch() != null) { wrapper.set("learning_reminder_switch", dto.getLearningReminderSwitch()); setCount++; }
//        if (dto.getReminderTime() != null) { wrapper.set("reminder_time", dto.getReminderTime()); setCount++; }
//        if (dto.getReminderMethod() != null) { wrapper.set("reminder_method", dto.getReminderMethod()); setCount++; }
//
//        if (setCount == 0) {
//            throw new RuntimeException("未提供任何更新字段");
//        }
//
//        userMapper.update(null, wrapper);
//        return UpdateUserInfoResponseDto.builder().success(true).build();
//    }
//
//    /** ---------------- 修改密码（自动识别用户） ---------------- **/
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public UpdateUserInfoResponseDto changePassword(String token, ChangePasswordRequestDto dto) {
//        String userId = jwtUtil.extractUserId(token);
//        if (userId == null || userId.isEmpty()) {
//            throw new RuntimeException("无法从Token中获取用户ID");
//        }
//
//        User user = userMapper.selectById(userId);
//        if (user == null) {
//            throw new RuntimeException("用户不存在");
//        }
//
//        if (!checkPassword(dto.getOldPassword(), user.getPassword())) {
//            throw new RuntimeException("旧密码错误");
//        }
//
//        if (dto.getNewPassword() == null || dto.getNewPassword().length() < 6) {
//            throw new RuntimeException("新密码长度不能少于6位");
//        }
//
//        String encrypted = encryptPassword(dto.getNewPassword());
//        UpdateWrapper<User> wrapper = new UpdateWrapper<>();
//        wrapper.eq("id", userId);
//        wrapper.set("password", encrypted);
//        userMapper.update(null, wrapper);
//
//        log.info("用户 [{}] 修改密码成功", userId);
//        return UpdateUserInfoResponseDto.builder().success(true).build();
//    }
//
//    /** ---------------- 上传头像 ---------------- **/
//    public UpdateUserInfoResponseDto uploadAvatar(
//            @RequestParam("file") MultipartFile file,
//            @RequestParam("userId") String userId) {
//        try {
//            String uploadDir = "C:/uploads/avatars/";
//            String originalName = file.getOriginalFilename();
//            String sanitizedName = originalName.replaceAll("[^a-zA-Z0-9\\.\\-_]", "_");
//            String fileName = userId + "_" + sanitizedName;
//
//            Path path = Paths.get(uploadDir, fileName);
//            Files.createDirectories(path.getParent());
//            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
//
//            String avatarUrl = "http://localhost:8088/uploads/avatars/" + fileName;
//
//            UpdateUserInfoRequestDto dto = new UpdateUserInfoRequestDto();
//            dto.setUserId(userId);
//            dto.setAvatarUrl(avatarUrl);
//            this.updateUserInfo(dto);
//
//            return UpdateUserInfoResponseDto.builder()
//                    .success(true)
//                    .avatarUrl(avatarUrl)
//                    .build();
//
//        } catch (Exception e) {
//            log.error("头像上传失败：{}", e.getMessage(), e);
//            return UpdateUserInfoResponseDto.builder().success(false).build();
//        }
//    }
//
//    /** ---------------- 工具方法 ---------------- **/
//    private String encryptPassword(String password) {
//        // TODO: 替换为真正的 BCrypt 加密
//        return password;
//    }
//
//    private boolean checkPassword(String rawPassword, String encodedPassword) {
//        // TODO: 替换为 BCrypt 校验
//        return rawPassword.equals(encodedPassword);
//    }
//}

package com.bytebroad.ai.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bytebroad.ai.learningreminder.task.LearningReminderTaskManager;
import com.bytebroad.ai.persistence.entity.User;
import com.bytebroad.ai.persistence.mapper.UserMapper;
import com.bytebroad.ai.user.dto.*;
import com.bytebroad.ai.user.service.UserService;
import com.bytebroad.ai.config.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private JwtUtil jwtUtil;

    // 加入第二个类独有的依赖：学习提醒任务管理器
    @Autowired
    private LearningReminderTaskManager reminderTaskManager;

    // 注入配置的路径和域名
    @Value("${avatar.upload-path}")
    private String avatarUploadPath;

    @Value("${avatar.access-path}")
    private String avatarAccessPath;

    @Value("${avatar.domain}")
    private String domain;

    @Override
    public UpdateUserInfoResponseDto uploadAvatar(MultipartFile file, String userId) {
        try {
            // 1. 校验文件类型和大小
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                throw new RuntimeException("请上传图片文件");
            }
            if (file.getSize() > 2 * 1024 * 1024) { // 2MB
                throw new RuntimeException("图片大小不能超过2MB");
            }

            // 2. 生成唯一文件名（避免重复）
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf(".")); // .jpg/.png
            String fileName = userId + "_" + UUID.randomUUID() + suffix; // 例如：123_xxx.jpg

            // 3. 确保存储目录存在
            File uploadDir = new File(avatarUploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs(); // 递归创建目录
            }

            // 4. 保存文件到本地
            File destFile = new File(avatarUploadPath + fileName);
            file.transferTo(destFile);

            // 5. 生成在线访问URL（关键）
            // accessPath是/avatars/**，取前缀/avatars/拼接文件名
            String avatarUrl = domain + avatarAccessPath.replace("**", "") + fileName;
            // 例如：http://localhost:8088/avatars/123_xxx.jpg

            // 6. 更新用户表中的头像URL
            UpdateUserInfoRequestDto dto = new UpdateUserInfoRequestDto();
            dto.setUserId(userId);
            dto.setAvatarUrl(avatarUrl);
            this.updateUserInfo(dto);

            // 7. 返回包含在线URL的响应
            return UpdateUserInfoResponseDto.builder()
                    .success(true)
                    .avatarUrl(avatarUrl) // 前端用此URL显示图片
                    .build();

        } catch (Exception e) {
            log.error("头像上传失败：{}", e.getMessage(), e);
            return UpdateUserInfoResponseDto.builder()
                    .success(false)
                    .build();
        }
    }
    /** ---------------- 注册 ---------------- **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public RegisterResponseDto register(RegisterRequestDto registerRequestDto) {
        // 加入第二个类的参数校验增强
        if (registerRequestDto.getEmail() == null || registerRequestDto.getEmail().isEmpty()) {
            throw new RuntimeException("邮箱不能为空");
        }
        if (registerRequestDto.getEmail().length() > 100) { // 新增长度限制
            throw new RuntimeException("邮箱长度不能超过100个字符");
        }
        if (registerRequestDto.getPassword() == null || registerRequestDto.getPassword().isEmpty()) {
            throw new RuntimeException("密码不能为空");
        }
        if (registerRequestDto.getPassword().length() > 100) { // 新增长度限制
            throw new RuntimeException("密码长度不能超过100个字符");
        }

        // 保留第一个类的查询逻辑
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email", registerRequestDto.getEmail());
        if (userMapper.selectCount(queryWrapper) > 0) {
            throw new RuntimeException("该邮箱已注册");
        }

        String encryptedPassword = encryptPassword(registerRequestDto.getPassword());
        User user = new User();
        user.setEmail(registerRequestDto.getEmail());
        user.setPassword(encryptedPassword);
        user.setLearningReminderSwitch(0); // 默认关闭提醒（第二个类规范）
        user.setUserRole("0");
        userMapper.insert(user);

        return RegisterResponseDto.builder()
                .userId(user.getId())
                .build();
    }


    /** ---------------- 登录 ---------------- **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        // 加入第二个类的参数校验增强
        if (loginRequestDto.getEmail() == null || loginRequestDto.getEmail().isEmpty()) {
            throw new RuntimeException("邮箱不能为空");
        }
        if (loginRequestDto.getEmail().length() > 100) { // 新增长度限制
            throw new RuntimeException("邮箱长度不能超过100个字符");
        }
        if (loginRequestDto.getPassword() == null || loginRequestDto.getPassword().isEmpty()) {
            throw new RuntimeException("密码不能为空");
        }
        if (loginRequestDto.getPassword().length() > 100) { // 新增长度限制
            throw new RuntimeException("密码长度不能超过100个字符");
        }

        // 保留第一个类的原有逻辑
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email", loginRequestDto.getEmail());
        User user = userMapper.selectOne(queryWrapper);
        if (user == null) {
            throw new RuntimeException("邮箱未注册");
        }

        if (!checkPassword(loginRequestDto.getPassword(), user.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        String token = jwtUtil.generateToken(user.getId()); // 保留第一个类的JWT生成
        log.info("用户 [{}] 登录成功，生成的 token: {}", user.getId(), token);

        return LoginResponseDto.builder()
                .success(true)
                .token(token)
                .userId(user.getId())
                .username(user.getUsername())
                .userRole(user.getUserRole())
                .build();
    }


    /** ---------------- 获取用户信息 ---------------- **/
    @Override
    @Transactional(readOnly = true)
    public GetUserInfoResponseDto getUserInfo(GetUserInfoRequestDto getUserInfoRequestDto) {
        // 加入第二个类的参数校验增强
        if (getUserInfoRequestDto.getUserId() == null || getUserInfoRequestDto.getUserId().isEmpty()) {
            throw new RuntimeException("用户ID不能为空");
        }
        if (getUserInfoRequestDto.getUserId().length() > 36) { // 新增长度限制
            throw new RuntimeException("用户ID长度不能超过36个字符");
        }

        // 保留第一个类的原有逻辑
        User user = userMapper.selectById(getUserInfoRequestDto.getUserId());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        return GetUserInfoResponseDto.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .account(user.getAccount())
                .email(user.getEmail())
                .avatarUrl(user.getAvatarUrl())
                .currentThesaurusId(user.getCurrentThesaurusId())
                .dailyNewWordGoal(user.getDailyNewWordGoal())
                .learningReminderSwitch(user.getLearningReminderSwitch())
                .reminderTime(user.getReminderTime())
                .reminderMethod(user.getReminderMethod())
                .build();
    }


    /** ---------------- 更新用户信息（核心整合） ---------------- **/
    /** ---------------- 更新用户信息（核心整合，修复空指针） ---------------- **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public UpdateUserInfoResponseDto updateUserInfo(UpdateUserInfoRequestDto dto) {
        // 参数校验增强
        if (dto.getUserId() == null || dto.getUserId().isEmpty()) {
            throw new RuntimeException("用户ID不能为空");
        }
        if (dto.getUserId().length() > 36) {
            throw new RuntimeException("用户ID长度不能超过36个字符");
        }
        if (dto.getUsername() != null && dto.getUsername().length() > 50) {
            throw new RuntimeException("用户名长度不能超过50个字符");
        }
        if (dto.getAccount() != null && dto.getAccount().length() > 20) {
            throw new RuntimeException("账号长度不能超过20个字符");
        }
        if (dto.getPassword() != null && dto.getPassword().length() > 100) {
            throw new RuntimeException("密码长度不能超过100个字符");
        }
        if (dto.getAvatarUrl() != null && dto.getAvatarUrl().length() > 255) {
            throw new RuntimeException("头像URL长度不能超过255个字符");
        }
        // 每日新词目标校验（整数且范围5-50）
        if (dto.getDailyNewWordGoal() != null) {
            int dailyGoal = dto.getDailyNewWordGoal();
            if (dailyGoal < 5 || dailyGoal > 200) {
                throw new RuntimeException("每日新词目标必须在5-200之间");
            }
        }
        // 提醒方式长度校验
        if (dto.getReminderMethod() != null && dto.getReminderMethod().length() > 20) {
            throw new RuntimeException("提醒方式长度不能超过20个字符");
        }

        // 查询用户是否存在
        User existingUser = userMapper.selectById(dto.getUserId());
        if (existingUser == null) {
            throw new RuntimeException("用户不存在");
        }

        // 1. 处理学习提醒开关（核心修复：确保oldSwitch和newSwitch永远非空）
        // 旧开关：数据库可能为NULL，默认0（关闭）
        Integer oldSwitch = existingUser.getLearningReminderSwitch();
        oldSwitch = (oldSwitch == null) ? 0 : oldSwitch;

        // 新开关：前端未传则用旧值（已确保非空）
        Integer newSwitch = dto.getLearningReminderSwitch();
        newSwitch = (newSwitch == null) ? oldSwitch : newSwitch;

        // 校验新开关值必须为0或1
        if (newSwitch != 0 && newSwitch != 1) {
            throw new RuntimeException("学习提醒开关只能为0或1");
        }

        // 2. 处理提醒时间（前端未传则用旧值）
        String oldReminderTime = existingUser.getReminderTime();
        String newReminderTime = dto.getReminderTime();
        newReminderTime = (newReminderTime == null) ? oldReminderTime : newReminderTime;

        // 构建更新条件
        UpdateWrapper<User> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", dto.getUserId());
        int setCount = 0;

        // 更新其他字段
        if (dto.getUsername() != null) {
            wrapper.set("username", dto.getUsername());
            setCount++;
        }
        if (dto.getAccount() != null) {
            wrapper.set("account", dto.getAccount());
            setCount++;
        }
        if (dto.getPassword() != null) {
            wrapper.set("password", encryptPassword(dto.getPassword()));
            setCount++;
        }
        if (dto.getAvatarUrl() != null) {
            wrapper.set("avatar_url", dto.getAvatarUrl());
            setCount++;
        }
        if (dto.getCurrentThesaurusId() != null) {
            wrapper.set("current_thesaurus_id", dto.getCurrentThesaurusId());
            setCount++;
        }
        if (dto.getDailyNewWordGoal() != null) {
            wrapper.set("daily_new_word_goal", dto.getDailyNewWordGoal());
            setCount++;
        }
        if (dto.getReminderMethod() != null) {
            wrapper.set("reminder_method", dto.getReminderMethod());
            setCount++;
        }

        // 3. 开关值变化时才更新（已确保非空，避免空指针）
        if (!newSwitch.equals(oldSwitch)) {
            wrapper.set("learning_reminder_switch", newSwitch);
            setCount++;
        }

        // 提醒时间变化时才更新
        if (newReminderTime != null && !newReminderTime.equals(oldReminderTime)) {
            wrapper.set("reminder_time", newReminderTime);
            setCount++;
        }

        // 无更新字段时抛异常
        if (setCount == 0) {
            throw new RuntimeException("未提供任何更新字段");
        }

        // 执行更新
        userMapper.update(null, wrapper);

        // 4. 判断提醒配置是否变更，更新定时任务
        boolean configChanged = !newSwitch.equals(oldSwitch)
                || (newReminderTime != null && !newReminderTime.equals(oldReminderTime));

        if (configChanged) {
            String finalOldTime = (oldSwitch == 1) ? oldReminderTime : "";
            String finalNewTime = (newSwitch == 1) ? newReminderTime : "";
            reminderTaskManager.updateUserReminderTime(finalOldTime, finalNewTime);
            log.info("用户[{}]提醒配置更新：旧开关[{}]旧时间[{}] → 新开关[{}]新时间[{}]",
                    dto.getUserId(), oldSwitch, oldReminderTime, newSwitch, newReminderTime);
        }

        return UpdateUserInfoResponseDto.builder().success(true).build();
    }


    /** ---------------- 修改密码（保留第一个类原有逻辑） ---------------- **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public UpdateUserInfoResponseDto changePassword(String token, ChangePasswordRequestDto dto) {
        String userId = jwtUtil.extractUserId(token);
        if (userId == null || userId.isEmpty()) {
            throw new RuntimeException("无法从Token中获取用户ID");
        }

        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        if (!checkPassword(dto.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("旧密码错误");
        }

        if (dto.getNewPassword() == null || dto.getNewPassword().length() < 6) {
            throw new RuntimeException("新密码长度不能少于6位");
        }

        String encrypted = encryptPassword(dto.getNewPassword());
        UpdateWrapper<User> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", userId);
        wrapper.set("password", encrypted);
        userMapper.update(null, wrapper);

        log.info("用户 [{}] 修改密码成功", userId);
        return UpdateUserInfoResponseDto.builder().success(true).build();
    }





    /** ---------------- 工具方法（保留第一个类结构） ---------------- **/
    private String encryptPassword(String password) {
        // TODO: 替换为真正的 BCrypt 加密
        return password;
    }

    private boolean checkPassword(String rawPassword, String encodedPassword) {
        // TODO: 替换为 BCrypt 校验
        return rawPassword.equals(encodedPassword);
    }
}