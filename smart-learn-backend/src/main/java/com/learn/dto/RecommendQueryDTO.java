package com.learn.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * 智能推荐查询DTO
 */
@Data
public class RecommendQueryDTO {
    @NotNull(message = "学生ID不能为空")
    private Long studentId; // 学生ID

    private Integer limit = 10; // 推荐题目数量，默认10
}