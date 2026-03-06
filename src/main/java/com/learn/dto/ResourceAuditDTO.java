package com.learn.dto;

import lombok.Data;

@Data
public class ResourceAuditDTO {
    private Long resourceId;
    private Integer auditStatus;
    private String rejectReason;
}