package com.learn.service;

import com.learn.vo.LearnDataVO;

/**
 * 学情分析服务
 */
public interface LearnDataService {
    // 获取学生个人学情数据
    LearnDataVO getStudentLearnData(Long studentId);

    // 获取班级学情数据
    LearnDataVO getClassLearnData(String className);
}