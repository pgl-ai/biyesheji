package com.learn.service;

import com.learn.vo.QuestionVO;

import java.util.List;

/**
 * 智能推荐服务（系统核心智能化）
 */
public interface RecommendService {
    // 根据学生错题知识点推荐题目（核心）
    List<QuestionVO> recommendByErrorKp(Long studentId, Integer limit);
}