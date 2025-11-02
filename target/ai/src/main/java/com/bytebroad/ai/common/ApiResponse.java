package com.bytebroad.ai.common;

import lombok.Data;

/**
 * 统一接口返回格式
 * @param <T> 响应数据类型
 */
@Data
public class ApiResponse<T> {
    /**
     * 状态码：200-成功，其他-失败（可自定义）
     */
    private int code;

    /**
     * 提示信息
     */
    private String msg;

    /**
     * 业务数据（成功时返回，失败时可为null）
     */
    private T data;

    // 私有构造器，禁止直接实例化
    private ApiResponse() {}

    /**
     * 成功响应（无数据）
     */
    public static <T> ApiResponse<T> success() {
        ApiResponse<T> response = new ApiResponse<>();
        response.code = 200;
        response.msg = "操作成功";
        response.data = null;
        return response;
    }

    /**
     * 成功响应（带数据）
     * @param data 业务数据
     */
    public static <T> ApiResponse<T> ok(T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.code = 200;
        response.msg = "操作成功";
        response.data = data;
        return response;
    }

    /**
     * 成功响应（带数据和自定义消息）
     * @param data 业务数据
     * @param msg 自定义消息
     */
    public static <T> ApiResponse<T> ok(T data, String msg) {
        ApiResponse<T> response = new ApiResponse<>();
        response.code = 200;
        response.msg = msg;
        response.data = data;
        return response;
    }

    /**
     * 失败响应（自定义状态码和消息）
     * @param code 状态码（非200）
     * @param msg 错误消息
     */
    public static <T> ApiResponse<T> error(int code, String msg) {
        ApiResponse<T> response = new ApiResponse<>();
        response.code = code;
        response.msg = msg;
        response.data = null;
        return response;
    }

    /**
     * 失败响应（默认状态码500）
     * @param msg 错误消息
     */
    public static <T> ApiResponse<T> error(String msg) {
        return error(500, msg);
    }
}