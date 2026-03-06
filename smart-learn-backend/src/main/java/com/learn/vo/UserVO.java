package com.learn.vo;

import lombok.Data;

/**
 * 用户信息VO
 */
@Data
public class UserVO {
    private Long userId; // 用户ID

    private String username; // 账号

    private String realName; // 真实姓名

    private String major; // 专业

    private String className; // 班级

    private Integer identifyType; // 身份类型

    private String avatar; // 头像

    private String token; // 令牌（登录返回）
}