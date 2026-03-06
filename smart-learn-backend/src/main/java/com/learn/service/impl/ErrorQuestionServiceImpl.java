package com.learn.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.learn.entity.ErrorQuestion;
import com.learn.entity.KnowledgePoint;
import com.learn.mapper.ErrorQuestionMapper;
import com.learn.mapper.KnowledgePointMapper;
import com.learn.service.ErrorQuestionService;
import com.learn.vo.ErrorStatVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 错题服务实现（智能化核心）
 */
@Service
public class ErrorQuestionServiceImpl extends BaseServiceImpl<ErrorQuestion, ErrorQuestionMapper> implements ErrorQuestionService {
    @Resource
    private KnowledgePointMapper knowledgePointMapper;

    // 收集错题（防止重复）
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean collectError(Long studentId, Long questionId, Long kpId, String wrongAnswer) {
        // 检查是否已存在该错题
        LambdaQueryWrapper<ErrorQuestion> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ErrorQuestion::getStudentId, studentId)
                .eq(ErrorQuestion::getQuestionId, questionId);
        if (this.count(wrapper) > 0) {
            return true; // 已存在，直接返回成功
        }
        // 新增错题
        ErrorQuestion errorQuestion = new ErrorQuestion();
        errorQuestion.setStudentId(studentId);
        errorQuestion.setQuestionId(questionId);
        errorQuestion.setKpId(kpId);
        errorQuestion.setWrongAnswer(wrongAnswer);
        errorQuestion.setReviewStatus(0); // 未复习
        return this.save(errorQuestion);
    }

    // 统计学生各知识点错题数（智能推荐核心）
    @Override
    public List<ErrorStatVO> countErrorByKp(Long studentId) {
        List<Map<String, Object>> errorMapList = baseMapper.countErrorByKp(studentId);
        List<ErrorStatVO> voList = new ArrayList<>();
        for (Map<String, Object> map : errorMapList) {
            Long kpId = Long.parseLong(map.get("kp_id").toString());
            Integer errorCount = Integer.parseInt(map.get("error_count").toString());
            // 获取知识点名称
            KnowledgePoint kp = knowledgePointMapper.selectById(kpId);
            if (kp == null) continue;
            ErrorStatVO vo = new ErrorStatVO();
            vo.setKpId(kpId);
            vo.setKpName(kp.getKpName());
            vo.setErrorCount(errorCount);
            voList.add(vo);
        }
        return voList;
    }

    // 标记错题已复习
    @Override
    public boolean markReview(Long eqId) {
        ErrorQuestion errorQuestion = this.getById(eqId);
        if (errorQuestion == null) return false;
        errorQuestion.setReviewStatus(1);
        return this.updateById(errorQuestion);
    }
}