package com.learn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learn.entity.LearnResource;
import com.learn.mapper.LearnResourceMapper;
import com.learn.service.LearnResourceService;
import com.learn.utils.ConvertUtils;
import com.learn.vo.LearnResourceVO;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LearnResourceServiceImpl extends ServiceImpl<LearnResourceMapper, LearnResource> implements LearnResourceService {

    @Override
    public List<LearnResourceVO> getAuditList() {
        List<LearnResource> list = this.lambdaQuery()
                .eq(LearnResource::getAuditStatus, 0)
                .list();
        return list.stream().map(ConvertUtils::convertToVO).collect(Collectors.toList());
    }

    @Override
    public boolean auditResource(Long resourceId, Integer auditStatus, String rejectReason) {
        LearnResource resource = this.getById(resourceId);
        if (resource == null) return false;
        resource.setAuditStatus(auditStatus);
        resource.setRejectReason(rejectReason);
        return this.updateById(resource);
    }
}