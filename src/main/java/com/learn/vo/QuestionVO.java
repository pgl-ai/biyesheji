package com.learn.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 试题VO
 */
@Data
public class QuestionVO {
    private Long questionId; // 试题ID

    private Integer questionType; // 题型

    private String questionStem; // 题干

    private String options; // 选项（JSON）

    private String answer; // 正确答案（学生端答题后返回）

    private String analysis; // 试题解析（学生端答题后返回）

    private Integer difficulty; // 难度

    private String kpName; // 知识点名称

    private Double errorRate; // 错误率

    private LocalDateTime createTime; // 创建时间
}