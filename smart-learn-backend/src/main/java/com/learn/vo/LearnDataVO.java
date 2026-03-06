package com.learn.vo;

import lombok.Data;

import java.util.Map;

/**
 * 学情分析VO
 */
@Data
public class LearnDataVO {
    private Integer totalQuestion; // 总答题数

    private Integer correctQuestion; // 正确数

    private Double correctRate; // 正确率

    private Map<String, Integer> kpCorrectMap; // 各知识点正确率

    private Integer finishTask; // 完成任务数

    private Integer totalTask; // 总任务数
}