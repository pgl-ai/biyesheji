package com.learn.controller;

import com.learn.common.Result;
import com.learn.dto.RecommendQueryDTO;
import com.learn.service.RecommendService;
import com.learn.vo.QuestionVO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * 智能推荐Controller（核心智能化接口）
 */
@RestController
@RequestMapping("/recommend")
public class RecommendController {
    @Resource
    private RecommendService recommendService;

    // 根据错题知识点推荐题目（学生端智能练习核心接口）
    @PostMapping("/question")
    public Result<List<QuestionVO>> recommendQuestion(@Valid @RequestBody RecommendQueryDTO dto) {
        List<QuestionVO> voList = recommendService.recommendByErrorKp(dto.getStudentId(), dto.getLimit());
        return Result.success(voList);
    }
}