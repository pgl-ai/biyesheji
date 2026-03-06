package com.learn.controller.student;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.learn.common.Result;
import com.learn.entity.LearnResource;
import com.learn.service.LearnResourceService;
import com.learn.utils.ConvertUtils;
import com.learn.vo.LearnResourceVO;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/student/resource")
public class ResourceController {

    @Resource
    private LearnResourceService learnResourceService;

    // 资源检索
    @GetMapping("/search")
    public Result<List<LearnResourceVO>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String resourceType,
            @RequestParam(required = false) String tags) {
        LambdaQueryWrapper<LearnResource> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LearnResource::getAuditStatus, 1); // 只显示通过审核的
        if (keyword != null) wrapper.like(LearnResource::getTitle, keyword);
        if (resourceType != null) wrapper.eq(LearnResource::getResourceType, resourceType);
        if (tags != null) wrapper.like(LearnResource::getTags, tags);
        List<LearnResource> list = learnResourceService.list(wrapper);
        return Result.success(list.stream().map(ConvertUtils::convertToVO).collect(Collectors.toList()));
    }
}