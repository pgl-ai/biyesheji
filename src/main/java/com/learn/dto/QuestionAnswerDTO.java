package com.learn.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * 答题入参DTO（智能批改/错题收集核心）
 */
@Data
public class QuestionAnswerDTO {
    @NotNull(message = "学生ID不能为空")
    private Long studentId; // 学生ID

    @NotNull(message = "试题ID不能为空")
    private Long questionId; // 试题ID

    @NotNull(message = "知识点ID不能为空")
    private Long kpId; // 知识点ID

    @NotNull(message = "答题来源不能为空")
    private Integer sourceType; // 来源：1日常练习，2在线测评

    private String studentAnswer; // 学生答案

    private Integer score; // 得分（教师批改用）
}