package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 错题本表 - 对应error_question（智能推荐核心）
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("error_question")
public class ErrorQuestion extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long eqId; // 错题ID

    private Long studentId; // 学生ID

    private Long questionId; // 试题ID

    private Long kpId; // 知识点ID

    private String wrongAnswer; // 错误答案

    private Integer reviewStatus; // 复习状态：0未复习，1已复习
}