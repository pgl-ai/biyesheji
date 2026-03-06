package com.learn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learn.entity.ErrorQuestion;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 错题Mapper（智能化核心）
 */
@Mapper
public interface ErrorQuestionMapper extends BaseMapper<ErrorQuestion> {
    // 统计学生各知识点的错题数（智能推荐核心）
    @Select("SELECT kp_id, COUNT(*) as error_count FROM error_question WHERE student_id = #{studentId} GROUP BY kp_id ORDER BY error_count DESC")
    List<java.util.Map<String, Object>> countErrorByKp(Long studentId);
}