package com.learn.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * 通用Service接口
 * @param <T> 实体类
 */
public interface BaseService<T> extends IService<T> {
    IPage<T> pageQuery(IPage<T> page, Map<String, Object> params);

    List<T> listQuery(Map<String, Object> params);
}