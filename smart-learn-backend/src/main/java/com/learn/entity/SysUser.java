package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户表 - 对应sys_user
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_user")
public class SysUser extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long userId; // 用户ID

    private String username; // 登录账号

    private String password; // 加密密码

    private String realName; // 真实姓名

    private Integer gender; // 性别：0女，1男

    private String major; // 专业

    private String className; // 班级

    private Integer identifyType; // 身份类型：1学生，2教师，3管理员

    private String avatar; // 头像地址
}