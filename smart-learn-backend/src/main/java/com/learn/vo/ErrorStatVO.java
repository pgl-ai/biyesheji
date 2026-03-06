package com.learn.vo;

import lombok.Data;

/**
 * 知识点错题统计VO（智能推荐核心）
 */
@Data
public class ErrorStatVO {
    private Long kpId; // 知识点ID

    private String kpName; // 知识点名称

    private Integer errorCount; // 错题数

    private Double errorRate; // 该知识点整体错误率
}