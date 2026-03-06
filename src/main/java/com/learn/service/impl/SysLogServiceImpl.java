package com.learn.service.impl;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learn.entity.SysLog;
import com.learn.mapper.SysLogMapper;
import com.learn.service.SysLogService;
import org.springframework.stereotype.Service;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@Service
public class SysLogServiceImpl extends ServiceImpl<SysLogMapper, SysLog> implements SysLogService {

    @Override
    public void exportLog(HttpServletResponse response) {
        try {
            List<SysLog> list = this.list();
            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-Disposition", "attachment;filename=sys_log.xlsx");
            EasyExcel.write(response.getOutputStream(), SysLog.class).sheet("系统操作日志").doWrite(list);
        } catch (IOException e) {
            throw new RuntimeException("日志导出失败：" + e.getMessage());
        }
    }
}