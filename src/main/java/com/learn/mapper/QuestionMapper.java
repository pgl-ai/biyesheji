package com.learn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learn.entity.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 试题Mapper（新增智能推荐专用查询）
 */
@Mapper
public interface QuestionMapper extends BaseMapper<Question> {
    // 根据知识点ID查询未做过的题目（智能推荐核心）
    @Select("SELECT q.* FROM question q WHERE q.kp_id = #{kpId} AND q.status = 1 AND q.question_id NOT IN " +
            "(SELECT ar.question_id FROM answer_record ar WHERE ar.student_id = #{studentId}) ORDER BY q.error_rate DESC LIMIT #{limit}")
    List<Question> selectUnansweredByKpId(Long studentId, Long kpId, Integer limit);
}