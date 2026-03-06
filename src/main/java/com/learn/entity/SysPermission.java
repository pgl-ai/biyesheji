package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 权限表 - 对应sys_permission
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_permission")
public class SysPermission extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long permId; // 权限ID

    private String permName; // 权限名称

    private String permCode; // 权限标识

    private String url; // 接口路径

    private String method; // 请求方式

    private Long parentId; // 父级权限ID

    private Integer status; // 状态：0禁用，1正常
}