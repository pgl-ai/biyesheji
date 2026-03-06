package com.learn.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learn.common.Result;
import com.learn.dto.ResourceAuditDTO;
import com.learn.entity.LearnResource;
import com.learn.service.LearnResourceService;
import com.learn.utils.ConvertUtils;
import com.learn.vo.LearnResourceVO;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;

/**
 * 学习资源Controller（资源上传/检索/收藏）
 */
@RestController
@RequestMapping("/resource")
public class LearnResourceController {
    @Resource
    private LearnResourceService learnResourceService;

    // 教师发布资源
    @PostMapping("/publish")
    public Result<Boolean> publishResource(@RequestParam String title,
                                           @RequestParam Integer resourceType,
                                           @RequestParam Long categoryId,
                                           @RequestParam String tags,
                                           @RequestParam Long publisherId,
                                           @RequestParam MultipartFile file) {
        // 实际开发中补充文件上传与资源入库逻辑
        return Result.success(true);
    }

    // 资源检索（关键词+分类筛选）✅ 修复：使用Service.lambdaQuery()
    @GetMapping("/search")
    public Result<List<LearnResource>> searchResource(@RequestParam String keyword,
                                                      @RequestParam(required = false) Long categoryId,
                                                      @RequestParam(required = false) Integer resourceType) {
        List<LearnResource> list = learnResourceService.lambdaQuery()
                .eq(LearnResource::getStatus, 1)
                .eq(LearnResource::getAuditStatus, 1)
                .like(LearnResource::getTitle, keyword)
                .eq(categoryId != null, LearnResource::getCategoryId, categoryId)
                .eq(resourceType != null, LearnResource::getResourceType, resourceType)
                .orderByDesc(LearnResource::getViewCount)
                .list();
        return Result.success(list);
    }

    // 资源收藏
    @PostMapping("/collect")
    public Result<Boolean> collectResource(@RequestParam Long studentId,
                                           @RequestParam Long resourceId) {
        // 实际开发中补充收藏逻辑
        return Result.success(true);
    }

    // 资源详情
    @GetMapping("/detail/{resourceId}")
    public Result<LearnResource> getResourceDetail(@PathVariable Long resourceId) {
        return Result.success(learnResourceService.getById(resourceId));
    }

    // 资源检索（补充标签筛选+热度排序，论文3.2.2学生端需求）
    @GetMapping("/resource/search")
    public Result<IPage<LearnResourceVO>> searchResource(
            @RequestParam String keyword,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Integer resourceType,
            @RequestParam(required = false) String tags, // 新增标签筛选
            @RequestParam(defaultValue = "view_count") String sortField, // 排序字段（浏览量/收藏量/下载量）
            @RequestParam(defaultValue = "desc") String sortOrder,
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size) {

        LambdaQueryWrapper<LearnResource> wrapper = new LambdaQueryWrapper<LearnResource>()
                .eq(LearnResource::getStatus, 1)
                .eq(LearnResource::getAuditStatus, 1)
                .like(LearnResource::getTitle, keyword)
                .eq(categoryId != null, LearnResource::getCategoryId, categoryId)
                .eq(resourceType != null, LearnResource::getResourceType, resourceType);

        // 标签筛选（支持多标签逗号分隔）
        if (StrUtil.isNotBlank(tags)) {
            String[] tagArr = tags.split(",");
            for (String tag : tagArr) {
                wrapper.like(LearnResource::getTags, tag);
            }
        }

        // 热度排序（论文4.3.2资源管理模块要求）
        if ("view_count".equals(sortField)) {
            wrapper.orderByDesc(LearnResource::getViewCount);
        } else if ("collect_count".equals(sortField)) {
            wrapper.orderByDesc(LearnResource::getCollectCount);
        }

        IPage<LearnResource> page = learnResourceService.page(new Page<>(current, size), wrapper);
        // 修复：使用工具类方法，而非this::convertToVO
        IPage<LearnResourceVO> voPage = page.convert(ConvertUtils::convertToVO);
        return Result.success(voPage);
    }

    // 资源审核（补充驳回原因，论文3.2.3管理员端需求）
    @PostMapping("/admin/resource/audit")
    public Result<Boolean> auditResource(@RequestBody ResourceAuditDTO dto) {
        LearnResource resource = learnResourceService.getById(dto.getResourceId());
        if (resource == null) return Result.error(404, "资源不存在");
        resource.setAuditStatus(dto.getAuditStatus()); // 1通过，2驳回
        if (dto.getAuditStatus() == 2) {
            resource.setRejectReason(dto.getRejectReason()); // 新增驳回原因存储
        }
        return Result.success(learnResourceService.updateById(resource));
    }
}