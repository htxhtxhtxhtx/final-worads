package com.bytebroad.ai.wordlearning.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通用接口响应封装
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private Integer code;
    private String msg;
    private Boolean success;
    private T data;

    // 成功响应
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(200, "success", true, data);
    }

    // 成功无数据
    public static <T> ApiResponse<T> ok() {
        return new ApiResponse<>(200, "success", true, null);
    }

    // ❗错误响应（缺这段你就报错）
    public static <T> ApiResponse<T> error(String msg) {
        return new ApiResponse<>(500, msg, false, null);
    }

    // 自定义响应
    public static <T> ApiResponse<T> of(int code, String msg, boolean success, T data) {
        return new ApiResponse<>(code, msg, success, data);
    }
}