package com.learn.controller;

import com.learn.common.Result;
import com.learn.entity.LearnTask;
import com.learn.entity.TaskSubmit;
import com.learn.service.LearnTaskService;
import com.learn.service.TaskSubmitService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 学习任务Controller（任务发布/提交/批改）
 */
@RestController
@RequestMapping("/task")
public class LearnTaskController {
    @Resource
    private LearnTaskService learnTaskService;
    @Resource
    private TaskSubmitService taskSubmitService;

    // 教师发布任务
    @PostMapping("/publish")
    public Result<Boolean> publishTask(@RequestBody LearnTask task) {
        return Result.success(learnTaskService.save(task));
    }

    // 学生提交任务
    @PostMapping("/submit")
    public Result<Boolean> submitTask(@RequestBody TaskSubmit submit) {
        return Result.success(taskSubmitService.save(submit));
    }

    // 教师批改任务
    @PutMapping("/correct")
    public Result<Boolean> correctTask(@RequestParam Long tsId,
                                       @RequestParam Integer score,
                                       @RequestParam String comment) {
        TaskSubmit submit = taskSubmitService.getById(tsId);
        if (submit == null) return Result.error(404, "提交记录不存在");
        submit.setScore(score);
        submit.setComment(comment);
        submit.setCorrectStatus(1); // 标记为已批改
        return Result.success(taskSubmitService.updateById(submit));
    }

    // 学生查询待完成任务
    @GetMapping("/student/pending/{studentId}")
    public Result<List<LearnTask>> getPendingTask(@PathVariable Long studentId) {
        // 实际开发中补充班级匹配与状态筛选逻辑
        List<LearnTask> list = learnTaskService.lambdaQuery()
                .eq(LearnTask::getStatus, 1)
                .orderByAsc(LearnTask::getDeadline)
                .list();
        return Result.success(list);
    }
}