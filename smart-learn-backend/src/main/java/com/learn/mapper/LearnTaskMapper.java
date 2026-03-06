package com.learn.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learn.entity.LearnTask;
import org.apache.ibatis.annotations.Mapper;
@Mapper
public interface LearnTaskMapper extends BaseMapper<LearnTask> {}