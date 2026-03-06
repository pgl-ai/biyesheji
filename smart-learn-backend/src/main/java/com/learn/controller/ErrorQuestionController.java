package com.learn.controller;

import com.learn.common.Result;
import com.learn.entity.ErrorQuestion;
import com.learn.service.ErrorQuestionService;
import com.learn.vo.ErrorStatVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 错题管理Controller（智能化核心）
 */
@RestController
@RequestMapping("/error/question")
public class ErrorQuestionController {
    @Resource
    private ErrorQuestionService errorQuestionService;

    // 统计学生各知识点错题数（智能推荐依据）
    @GetMapping("/stat/{studentId}")
    public Result<List<ErrorStatVO>> countErrorByKp(@PathVariable Long studentId) {
        return Result.success(errorQuestionService.countErrorByKp(studentId));
    }

    // 标记错题已复习
    @PutMapping("/review/{eqId}")
    public Result<Boolean> markReview(@PathVariable Long eqId) {
        return Result.success(errorQuestionService.markReview(eqId));
    }

    // 获取学生错题列表 ✅ 修复完成
    @GetMapping("/list/{studentId}")
    public Result<List<ErrorQuestion>> getErrorList(@PathVariable Long studentId) {
        // 修复：使用 Service 层链式 lambda 查询，无报错
        List<ErrorQuestion> list = errorQuestionService.lambdaQuery()
                .eq(ErrorQuestion::getStudentId, studentId)
                .orderByDesc(ErrorQuestion::getCreateTime)
                .list();
        return Result.success(list);
    }

    // 删除错题
    @DeleteMapping("/{eqId}")
    public Result<Boolean> deleteError(@PathVariable Long eqId) {
        return Result.success(errorQuestionService.removeById(eqId));
    }
}