package com.learn.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.learn.common.Constant;
import com.learn.entity.AnswerRecord;
import com.learn.entity.Question;
import com.learn.entity.KnowledgePoint;
import com.learn.mapper.AnswerRecordMapper;
import com.learn.mapper.QuestionMapper;
import com.learn.mapper.KnowledgePointMapper;
import com.learn.dto.QuestionAnswerDTO;
import com.learn.service.QuestionService;
import com.learn.service.ErrorQuestionService;
import com.learn.vo.QuestionVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
@Service
public class QuestionServiceImpl extends BaseServiceImpl<Question, QuestionMapper> implements QuestionService {
    @Resource
    private AnswerRecordMapper answerRecordMapper;
    @Resource
    private ErrorQuestionService errorQuestionService;
    @Resource
    private KnowledgePointMapper knowledgePointMapper;

    // 智能批改答题（核心：自动判分+错题收集）
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean answerQuestion(QuestionAnswerDTO dto) {
        Question question = this.getById(dto.getQuestionId());
        if (question == null) {
            throw new RuntimeException("试题不存在");
        }
        // 1. 判分：客观题自动判分，主观题暂存（教师批改）
        Integer isCorrect = 0;
        if (dto.getStudentAnswer() != null && dto.getStudentAnswer().equals(question.getAnswer())) {
            isCorrect = 1;
            dto.setScore(10); // 客观题每题10分
        }
        // 2. 保存答题记录
        AnswerRecord record = new AnswerRecord();
        BeanUtils.copyProperties(dto, record);
        record.setIsCorrect(isCorrect);
        answerRecordMapper.insert(record);
        // 3. 错误则收集到错题本（智能化核心）
        if (isCorrect == 0) {
            errorQuestionService.collectError(dto.getStudentId(), dto.getQuestionId(), dto.getKpId(), dto.getStudentAnswer());
        }
        return true;
    }

    @Override
    public List<QuestionVO> listByKpId(Long kpId, Integer limit) {
        List<Question> questionList = baseMapper.selectList(
                new LambdaQueryWrapper<Question>()
                        .eq(Question::getKpId, kpId)
                        .eq(Question::getStatus, 1)
                        .last("LIMIT " + limit)
        );
        List<QuestionVO> voList = new ArrayList<>();
        for (Question q : questionList) {
            QuestionVO vo = new QuestionVO();
            BeanUtils.copyProperties(q, vo);
            KnowledgePoint kp = knowledgePointMapper.selectById(q.getKpId());
            if (kp != null) vo.setKpName(kp.getKpName());
            voList.add(vo);
        }
        return voList;
    }
}