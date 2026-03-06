package com.learn.utils;

import com.learn.entity.LearnResource;
import com.learn.vo.LearnResourceVO;
import org.springframework.beans.BeanUtils;

public class ConvertUtils {
    // 资源实体转VO
    public static LearnResourceVO convertToVO(LearnResource resource) {
        LearnResourceVO vo = new LearnResourceVO();
        BeanUtils.copyProperties(resource, vo);
        return vo;
    }
}