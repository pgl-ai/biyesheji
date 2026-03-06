package com.learn.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

/**
 * 用户登录DTO
 */
@Data
public class UserLoginDTO {
    @NotBlank(message = "账号不能为空")
    private String username; // 账号

    @NotBlank(message = "密码不能为空")
    private String password; // 密码

    @NotBlank(message = "用户类型不能为空")
    private String userType; // 学生/教师/管理员
}