package com.learn.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learn.entity.ExamQuestion;
import com.learn.mapper.ExamQuestionMapper;
import com.learn.service.ExamQuestionService;
import org.springframework.stereotype.Service;

@Service
public class ExamQuestionServiceImpl extends ServiceImpl<ExamQuestionMapper, ExamQuestion> implements ExamQuestionService {
}