package com.learn.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learn.entity.LearnResource;
import com.learn.vo.LearnResourceVO;
import java.util.List;

public interface LearnResourceService extends IService<LearnResource> {
    List<LearnResourceVO> getAuditList();
    boolean auditResource(Long resourceId, Integer auditStatus, String rejectReason);
}