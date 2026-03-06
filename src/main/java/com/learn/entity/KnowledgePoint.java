package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 知识点表 - 对应knowledge_point（智能推荐核心）
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("knowledge_point")
public class KnowledgePoint extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long kpId; // 知识点ID

    private String kpName; // 知识点名称

    private String kpDesc; // 知识点描述

    private Integer status; // 状态：0禁用，1正常
}