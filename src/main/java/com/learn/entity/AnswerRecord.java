package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 答题记录表 - 对应answer_record
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("answer_record")
public class AnswerRecord extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long recordId; // 记录ID

    private Long studentId; // 学生ID

    private Long questionId; // 试题ID

    private Long kpId; // 知识点ID（冗余，方便统计）

    private String studentAnswer; // 学生答案

    private Integer isCorrect; // 是否正确：0错误，1正确

    private Integer score; // 得分

    private Integer sourceType; // 来源：1日常练习，2在线测评
}