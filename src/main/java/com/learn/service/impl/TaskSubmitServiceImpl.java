package com.learn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learn.entity.TaskSubmit;
import com.learn.mapper.TaskSubmitMapper;
import com.learn.service.TaskSubmitService;
import org.springframework.stereotype.Service;

@Service
public class TaskSubmitServiceImpl extends ServiceImpl<TaskSubmitMapper, TaskSubmit> implements TaskSubmitService {
}