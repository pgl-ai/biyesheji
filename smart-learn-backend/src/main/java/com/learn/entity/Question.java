package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 试题表 - 对应question
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("question")
public class Question extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long questionId; // 试题ID

    private Integer questionType; // 题型：1单选，2多选，3判断，4简答

    private String questionStem; // 题干

    private String options; // 选项（JSON格式）

    private String answer; // 正确答案

    private String analysis; // 试题解析

    private Integer difficulty; // 难度：1简单，2中等，3困难

    private Long kpId; // 知识点ID（关联推荐）

    private Long creatorId; // 创建者ID

    private Double errorRate; // 错误率（智能推荐用）

    private Integer status; // 状态：0禁用，1正常
}