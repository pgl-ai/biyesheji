package com.learn.service;
import com.learn.entity.Question;
import com.learn.dto.QuestionAnswerDTO;
import com.learn.vo.QuestionVO;
import java.util.List;
public interface QuestionService extends BaseService<Question> {
    // 智能批改答题
    boolean answerQuestion(QuestionAnswerDTO dto);
    // 根据知识点查询题目
    List<QuestionVO> listByKpId(Long kpId, Integer limit);
}