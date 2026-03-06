package com.learn.service;

import com.learn.entity.ErrorQuestion;
import com.learn.vo.ErrorStatVO;

import java.util.List;

/**
 * 错题服务（智能化核心）
 */
public interface ErrorQuestionService extends BaseService<ErrorQuestion> {
    // 收集错题
    boolean collectError(Long studentId, Long questionId, Long kpId, String wrongAnswer);

    // 统计学生各知识点错题数
    List<ErrorStatVO> countErrorByKp(Long studentId);

    // 标记错题已复习
    boolean markReview(Long eqId);
}