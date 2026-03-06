package com.learn.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.learn.entity.KnowledgePoint;
import com.learn.entity.Question;
import com.learn.mapper.KnowledgePointMapper;
import com.learn.mapper.QuestionMapper;
import com.learn.service.RecommendService;
import com.learn.vo.QuestionVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 智能推荐服务实现（核心逻辑：错题知识点→推荐未做题/易错题）
 * 匹配规则：1. 统计学生错题最多的前3个知识点 2. 推荐各知识点下未做过的、错误率高的题目
 */
@Service
public class RecommendServiceImpl implements RecommendService {
    @Resource
    private QuestionMapper questionMapper;
    @Resource
    private KnowledgePointMapper knowledgePointMapper;
    @Resource
    private com.learn.service.ErrorQuestionService errorQuestionService;

    @Override
    public List<QuestionVO> recommendByErrorKp(Long studentId, Integer limit) {
        List<QuestionVO> recommendList = new ArrayList<>();
        // 1. 获取学生错题最多的前3个知识点（推荐核心依据）
        List<com.learn.vo.ErrorStatVO> errorStatList = errorQuestionService.countErrorByKp(studentId);
        if (errorStatList.isEmpty()) {
            // 无错题，推荐高频易错知识点题目
            return recommendHotQuestion(limit);
        }
        // 2. 取前3个错题知识点，每个知识点推荐limit/3道题
        int perKpLimit = limit / Math.min(3, errorStatList.size());
        for (int i = 0; i < Math.min(3, errorStatList.size()); i++) {
            Long kpId = errorStatList.get(i).getKpId();
            // 3. 查询该知识点下学生未做过的、按错误率降序的题目（智能推荐核心查询）
            List<Question> questionList = questionMapper.selectUnansweredByKpId(studentId, kpId, perKpLimit);
            // 4. 转换为VO
            for (Question question : questionList) {
                QuestionVO vo = new QuestionVO();
                BeanUtils.copyProperties(question, vo);
                // 补充知识点名称
                KnowledgePoint kp = knowledgePointMapper.selectById(question.getKpId());
                if (kp != null) {
                    vo.setKpName(kp.getKpName());
                }
                recommendList.add(vo);
            }
        }
        return recommendList;
    }

    // 无错题时推荐高频易错知识点题目
    private List<QuestionVO> recommendHotQuestion(Integer limit) {
        List<Question> questionList = questionMapper.selectList(
                new LambdaQueryWrapper<Question>()
                        .eq(Question::getStatus, 1)
                        .orderByDesc(Question::getErrorRate)
                        .last("LIMIT " + limit)
        );
        List<QuestionVO> voList = new ArrayList<>();
        for (Question question : questionList) {
            QuestionVO vo = new QuestionVO();
            BeanUtils.copyProperties(question, vo);
            KnowledgePoint kp = knowledgePointMapper.selectById(question.getKpId());
            if (kp != null) {
                vo.setKpName(kp.getKpName());
            }
            voList.add(vo);
        }
        return voList;
    }
}