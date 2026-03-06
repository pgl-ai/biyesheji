package com.learn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.learn.common.Result;
import com.learn.entity.AnswerRecord;
import com.learn.entity.KnowledgePoint;
import com.learn.entity.LearnRecord;
import com.learn.entity.LearnResource;
import com.learn.mapper.AnswerRecordMapper;
import com.learn.mapper.KnowledgePointMapper;
import com.learn.mapper.LearnRecordMapper;
import com.learn.mapper.LearnResourceMapper;
import com.learn.service.LearnDataService;
import com.learn.vo.KpMasteryVO;
import com.learn.vo.LearnDataDetailVO;
import com.learn.vo.LearnDataVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 学情分析Controller（数据可视化核心）
 */
@RestController
@RequestMapping("/learn/data")
public class LearnDataController {
    @Resource
    private LearnDataService learnDataService;

    @Resource
    private LearnRecordMapper learnRecordMapper;

    @Resource
    private LearnResourceMapper learnResourceMapper;

    @Resource
    private AnswerRecordMapper answerRecordMapper;

    @Resource
    private KnowledgePointMapper knowledgePointMapper;

    // 获取学生个人学情数据（可视化依据）
    @GetMapping("/student/{studentId}")
    public Result<LearnDataVO> getStudentData(@PathVariable Long studentId) {
        return Result.success(learnDataService.getStudentLearnData(studentId));
    }

    // 获取班级学情数据（教师端）
    @GetMapping("/class/{className}")
    public Result<LearnDataVO> getClassData(@PathVariable String className) {
        return Result.success(learnDataService.getClassLearnData(className));
    }

    // 补充学习时长+资源浏览量统计（论文3.2.2学生端需求）
    @GetMapping("/detail/{studentId}") // 修正：去掉重复的 /learn/data
    public Result<LearnDataDetailVO> getLearnDataDetail(@PathVariable Long studentId) {
        LearnDataDetailVO vo = new LearnDataDetailVO();

        // 1. 学习时长统计（基于学习记录表learn_record）
        LambdaQueryWrapper<LearnRecord> recordWrapper = new LambdaQueryWrapper<LearnRecord>()
                .eq(LearnRecord::getStudentId, studentId)
                .between(LearnRecord::getCreateTime,
                        LocalDateTime.now().minusDays(30), LocalDateTime.now());
        List<LearnRecord> recordList = learnRecordMapper.selectList(recordWrapper);
        // 统计每日学习时长（分钟）
        Map<String, Integer> dailyDuration = recordList.stream()
                .collect(Collectors.groupingBy(
                        r -> r.getCreateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                        Collectors.summingInt(LearnRecord::getDuration)
                ));
        vo.setDailyDuration(dailyDuration);

        // 2. 资源浏览量统计
        Long viewCount = learnResourceMapper.selectCount(
                new LambdaQueryWrapper<LearnResource>()
                        .inSql(LearnResource::getResourceId,
                                "SELECT resource_id FROM resource_view WHERE student_id = " + studentId)
        );
        vo.setResourceViewCount(viewCount.intValue());

        // 3. 知识点掌握程度（错题数/总答题数）
        List<Map<String, Object>> kpMastery = answerRecordMapper.selectMaps(
                new QueryWrapper<AnswerRecord>()
                        .select("kp_id, COUNT(*) as total, SUM(is_correct) as correct")
                        .eq("student_id", studentId)
                        .groupBy("kp_id")
        );
        vo.setKpMasteryList(kpMastery.stream().map(map -> {
            KpMasteryVO kpVO = new KpMasteryVO();
            kpVO.setKpId(Long.parseLong(map.get("kp_id").toString()));
            kpVO.setTotal(Integer.parseInt(map.get("total").toString()));
            kpVO.setCorrect(Integer.parseInt(map.get("correct").toString()));
            kpVO.setMasteryRate((double) kpVO.getCorrect() / kpVO.getTotal() * 100);
            // 补充知识点名称
            KnowledgePoint kp = knowledgePointMapper.selectById(kpVO.getKpId());
            kpVO.setKpName(kp.getKpName());
            return kpVO;
        }).collect(Collectors.toList()));

        return Result.success(vo);
    }
}