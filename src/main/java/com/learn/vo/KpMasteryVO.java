package com.learn.vo;

import lombok.Data;

@Data
public class KpMasteryVO {
    private Long kpId;
    private String kpName;
    private Integer total;
    private Integer correct;
    private Double masteryRate;
}