package com.learn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 系统操作日志实体类（完全匹配你的表结构）
 */
@Data
@TableName("sys_log")
public class SysLog {
    @TableId(type = IdType.AUTO)
    private Long logId;          // log_id（自增主键）
    private Long userId;         // user_id（操作用户ID）
    private String username;     // username（操作用户名）
    private String operation;    // operation（操作内容）
    private String requestUrl;   // request_url（请求URL）
    private String requestMethod;// request_method（请求方式）
    private String requestParam; // request_param（请求参数）
    private String ip;           // ip（操作IP）
    private LocalDateTime operateTime; // operate_time（操作时间）
}