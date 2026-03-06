package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("learn_record")
public class LearnRecord extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long recordId;
    private Long studentId;
    private Long resourceId;
    private Integer duration; // 学习时长（分钟）
    private LocalDateTime createTime;
}