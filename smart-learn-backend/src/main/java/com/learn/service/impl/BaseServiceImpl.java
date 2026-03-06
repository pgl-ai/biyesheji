package com.learn.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.ReflectionKit;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learn.service.BaseService;

import java.util.List;
import java.util.Map;

/**
 * 通用Service实现
 * @param <T> 实体类
 * @param <M> Mapper
 */
public class BaseServiceImpl<T, M extends com.baomidou.mybatisplus.core.mapper.BaseMapper<T>>
        extends ServiceImpl<M, T> implements BaseService<T> {

    @Override
    public IPage<T> pageQuery(IPage<T> page, Map<String, Object> params) {
        return this.page(page, buildQueryWrapper(params));
    }

    @Override
    public List<T> listQuery(Map<String, Object> params) {
        return this.list(buildQueryWrapper(params));
    }

    private LambdaQueryWrapper<T> buildQueryWrapper(Map<String, Object> params) {
        LambdaQueryWrapper<T> wrapper = new LambdaQueryWrapper<>();
        return wrapper;
    }
}