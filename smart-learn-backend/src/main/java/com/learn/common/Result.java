package com.learn.common;

import lombok.Data;

/**
 * 统一响应结果类
 * 遵循论文接口返回规范
 */
@Data
public class Result<T> {
    private Integer code; // 状态码：200成功，400参数错误，401未授权，403权限不足，500服务器错误
    private String msg;   // 提示信息
    private T data;       // 业务数据

    // 成功返回（带数据）
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    // 成功返回（无数据）
    public static <T> Result<T> success() {
        return success(null);
    }

    // 失败返回
    public static <T> Result<T> error(Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }

    // 通用失败返回
    public static <T> Result<T> error(String msg) {
        return error(500, msg);
    }
}