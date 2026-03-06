package com.learn.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.learn.entity.AnswerRecord;
import com.learn.entity.LearnTask;
import com.learn.entity.TaskSubmit;
import com.learn.mapper.AnswerRecordMapper;
import com.learn.mapper.LearnTaskMapper;
import com.learn.mapper.TaskSubmitMapper;
import com.learn.service.LearnDataService;
import com.learn.vo.LearnDataVO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * 学情分析服务实现
 */
@Service
public class LearnDataServiceImpl implements LearnDataService {
    @Resource
    private AnswerRecordMapper answerRecordMapper;
    @Resource
    private LearnTaskMapper learnTaskMapper;
    @Resource
    private TaskSubmitMapper taskSubmitMapper;

    @Override
    public LearnDataVO getStudentLearnData(Long studentId) {
        LearnDataVO vo = new LearnDataVO();
        // 1. 统计答题数据 ✅ 修复：直接创建LambdaQueryWrapper实例
        long total = answerRecordMapper.selectCount(
                new LambdaQueryWrapper<AnswerRecord>()
                        .eq(AnswerRecord::getStudentId, studentId)
        );
        long correct = answerRecordMapper.selectCount(
                new LambdaQueryWrapper<AnswerRecord>()
                        .eq(AnswerRecord::getStudentId, studentId)
                        .eq(AnswerRecord::getIsCorrect, 1)
        );
        vo.setTotalQuestion((int) total);
        vo.setCorrectQuestion((int) correct);
        vo.setCorrectRate(total == 0 ? 0.0 : (double) correct / total * 100);

        // 2. 统计任务数据
        long finishTask = taskSubmitMapper.selectCount(
                new LambdaQueryWrapper<TaskSubmit>()
                        .eq(TaskSubmit::getStudentId, studentId)
        );
        long totalTask = learnTaskMapper.selectCount(
                new LambdaQueryWrapper<LearnTask>()
                        .eq(LearnTask::getStatus, 1)
                        .like(LearnTask::getClassList, "," + studentId + ",")
        );
        vo.setFinishTask((int) finishTask);
        vo.setTotalTask((int) totalTask);

        // 3. 各知识点正确率统计
        Map<String, Integer> kpCorrectMap = new HashMap<>();
        // 简化实现：可根据answer_record的kp_id分组统计
        vo.setKpCorrectMap(kpCorrectMap);

        return vo;
    }

    @Override
    public LearnDataVO getClassLearnData(String className) {
        LearnDataVO vo = new LearnDataVO();
        // 班级学情统计：略（毕业设计可简化，核心实现学生个人即可）
        return vo;
    }
}