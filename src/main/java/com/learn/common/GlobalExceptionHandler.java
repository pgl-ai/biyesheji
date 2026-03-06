package com.learn.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;

/**
 * 全局异常处理器
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 参数校验异常
    @ExceptionHandler(BindException.class)
    public Result<Object> bindException(BindException e, HttpServletRequest request) {
        log.error("参数校验异常：{}，请求地址：{}", e.getMessage(), request.getRequestURI());
        String msg = e.getBindingResult().getFieldError().getDefaultMessage();
        return Result.error(400, msg);
    }

    // 密码错误/账号不存在
    @ExceptionHandler(BadCredentialsException.class)
    public Result<Object> badCredentialsException(BadCredentialsException e, HttpServletRequest request) {
        log.error("认证失败：{}，请求地址：{}", e.getMessage(), request.getRequestURI());
        return Result.error(401, "账号或密码错误");
    }

    // 权限不足
    @ExceptionHandler(AccessDeniedException.class)
    public Result<Object> accessDeniedException(AccessDeniedException e, HttpServletRequest request) {
        log.error("权限不足：{}，请求地址：{}", e.getMessage(), request.getRequestURI());
        return Result.error(403, "您没有该操作的权限");
    }

    // 通用异常
    @ExceptionHandler(Exception.class)
    public Result<Object> exception(Exception e, HttpServletRequest request) {
        log.error("系统异常：", e);
        log.error("请求地址：{}", request.getRequestURI());
        return Result.error(500, "系统内部错误，请联系管理员");
    }
}