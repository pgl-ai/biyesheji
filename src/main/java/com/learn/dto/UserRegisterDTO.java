package com.learn.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 用户注册DTO
 */
@Data
public class UserRegisterDTO {
    @NotBlank(message = "账号不能为空")
    private String username; // 账号

    @NotBlank(message = "密码不能为空")
    private String password; // 密码

    @NotBlank(message = "确认密码不能为空")
    private String confirmPwd; // 确认密码

    @NotBlank(message = "真实姓名不能为空")
    private String realName; // 真实姓名

    @NotNull(message = "性别不能为空")
    private Integer gender; // 性别

    @NotBlank(message = "专业不能为空")
    private String major; // 专业

    @NotBlank(message = "班级不能为空")
    private String className; // 班级

    @NotNull(message = "身份类型不能为空")
    private Integer identifyType; // 身份类型
}