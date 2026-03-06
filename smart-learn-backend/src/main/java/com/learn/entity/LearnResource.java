package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 学习资源表 - 对应learn_resource
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("learn_resource")
public class LearnResource extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long resourceId; // 资源ID

    private String title; // 资源标题

    private Integer resourceType; // 资源类型：1文档，2视频，3试卷

    private Long categoryId; // 资源分类ID

    private String tags; // 资源标签（逗号分隔）

    private String resourceUrl; // 资源地址

    private Long publisherId; // 发布者ID

    private Integer viewCount; // 浏览量

    private Integer collectCount; // 收藏量

    private Integer auditStatus; // 审核状态：0待审核，1通过，2驳回

    private Integer status; // 状态：0下架，1上架

    private String rejectReason; // 驳回原因
}