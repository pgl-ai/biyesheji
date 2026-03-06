package com.learn.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learn.entity.SysLog;
import javax.servlet.http.HttpServletResponse;

public interface SysLogService extends IService<SysLog> {
    void exportLog(HttpServletResponse response);
}