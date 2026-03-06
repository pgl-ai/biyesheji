package com.learn.controller.admin;

import com.learn.common.Result;
import com.learn.entity.SysLog;
import com.learn.service.SysLogService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/admin/log")
@PreAuthorize("hasRole('ADMIN')")
public class SysLogController {

    @Resource
    private SysLogService sysLogService;

    // 获取日志列表
    @GetMapping("/list")
    public Result<List<SysLog>> getLogList() {
        return Result.success(sysLogService.list());
    }

    // 导出日志
    @GetMapping("/export")
    public void exportLog(HttpServletResponse response) {
        sysLogService.exportLog(response);
    }
}