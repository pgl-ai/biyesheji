package com.learn.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LearnResourceVO {
    private Long resourceId;
    private String title;
    private String resourceType;
    private String tags;
    private String url;
    private Integer viewCount;
    private Integer collectCount;
    private Integer auditStatus;
    private String rejectReason;
    private LocalDateTime createTime;
}