package com.learn.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ExamCreateDTO {
    private String title;
    private Long kpId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer difficulty;
    private Integer questionCount;
    private Integer singleScore;
}