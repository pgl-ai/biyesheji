package com.learn.controller.admin;

import com.learn.common.Result;
import com.learn.dto.ResourceAuditDTO;
import com.learn.service.LearnResourceService;
import com.learn.vo.LearnResourceVO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/admin/resource")
@PreAuthorize("hasRole('ADMIN')")
public class ResourceAuditController {

    @Resource
    private LearnResourceService learnResourceService;

    // 获取待审核资源
    @GetMapping("/audit-list")
    public Result<List<LearnResourceVO>> getAuditList() {
        return Result.success(learnResourceService.getAuditList());
    }

    // 审核资源（适配DTO）
    @PostMapping("/audit")
    public Result<Boolean> auditResource(@RequestBody ResourceAuditDTO dto) {
        return Result.success(learnResourceService.auditResource(
                dto.getResourceId(),
                dto.getAuditStatus(),
                dto.getRejectReason()
        ));
    }
}