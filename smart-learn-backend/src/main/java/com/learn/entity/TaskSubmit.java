package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 任务提交表 - 对应task_submit
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("task_submit")
public class TaskSubmit extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long tsId; // 提交ID

    private Long taskId; // 任务ID

    private Long studentId; // 学生ID

    private String submitContent; // 提交内容

    private String submitFileUrl; // 提交文件地址

    private Integer score; // 得分

    private String comment; // 教师评语

    private Integer correctStatus; // 批改状态：0未批改，1已批改
}