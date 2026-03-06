package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色表 - 对应sys_role
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_role")
public class SysRole extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long roleId; // 角色ID

    private String roleName; // 角色名称

    private String roleCode; // 角色标识（如ROLE_STUDENT）

    private Integer status; // 状态：0禁用，1正常

    private String description; // 角色描述
}