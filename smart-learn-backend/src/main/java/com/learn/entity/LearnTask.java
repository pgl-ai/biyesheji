package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 学习任务表 - 对应learn_task
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("learn_task")
public class LearnTask extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long taskId; // 任务ID

    private String title; // 任务标题

    private String content; // 任务要求

    private LocalDateTime deadline; // 截止时间

    private Long publisherId; // 发布者ID

    private String classList; // 关联班级（逗号分隔）

    private String attachmentUrl; // 附件地址

    private Integer submitCount; // 提交人数

    private Integer status; // 状态：0撤销，1进行中，2已截止
}