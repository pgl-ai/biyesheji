package com.learn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learn.entity.LearnTask;
import com.learn.mapper.LearnTaskMapper;
import com.learn.service.LearnTaskService;
import org.springframework.stereotype.Service;

@Service
public class LearnTaskServiceImpl extends ServiceImpl<LearnTaskMapper, LearnTask> implements LearnTaskService {

}