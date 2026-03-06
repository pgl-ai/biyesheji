package com.learn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.learn.common.Result;
import com.learn.dto.ExamCreateDTO;
import com.learn.dto.QuestionAnswerDTO;
import com.learn.entity.Exam;
import com.learn.entity.ExamQuestion;
import com.learn.entity.Question;
import com.learn.mapper.ExamMapper;
import com.learn.mapper.ExamQuestionMapper;
import com.learn.mapper.QuestionMapper;
import com.learn.service.ExamQuestionService;
import com.learn.service.QuestionService;
import com.learn.utils.SecurityUtils;
import com.learn.vo.QuestionVO;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 试题与答题Controller（在线练习/自动批改核心）
 */
@RestController
@RequestMapping("/question")
public class QuestionController {
    @Resource
    private QuestionService questionService;

    @Resource
    private QuestionMapper questionMapper;

    @Resource
    private ExamMapper examMapper;

    @Resource
    private ExamQuestionMapper examQuestionMapper;

    @Resource
    private ExamQuestionService examQuestionService;

    // 智能批改答题（自动判分+错题收集）
    @PostMapping("/answer")
    public Result<Boolean> answerQuestion(@Valid @RequestBody QuestionAnswerDTO dto) {
        return Result.success(questionService.answerQuestion(dto));
    }

    // 根据知识点查询题目（手动筛选练习）
    @GetMapping("/list-by-kp")
    public Result<List<QuestionVO>> listByKpId(@RequestParam Long kpId,
                                               @RequestParam(defaultValue = "10") Integer limit) {
        return Result.success(questionService.listByKpId(kpId, limit));
    }

    // 教师新增试题
    @PostMapping("/add")
    public Result<Boolean> addQuestion(@RequestBody QuestionVO vo) {
        // 实际开发中补充参数转换与新增逻辑
        return Result.success(true);
    }

    // 获取试题详情
    @GetMapping("/detail/{questionId}")
    public Result<QuestionVO> getQuestionDetail(@PathVariable Long questionId) {
        // 实际开发中补充查询逻辑
        return Result.success(new QuestionVO());
    }

    // 批量导入试题（论文4.3.2在线练习模块需求）
    @PostMapping("/teacher/question/batch-import")
    public Result<Boolean> batchImportQuestion(
            @RequestParam("file") MultipartFile file,
            @RequestParam Long kpId,
            @RequestParam Integer difficulty) throws Exception {
        // 简化实现：读取Excel文件（实际需引入easyexcel依赖）
        List<Question> questionList = new ArrayList<>();
        // 模拟Excel解析逻辑：读取题干、选项、答案、解析
        // ...（实际开发需用EasyExcel工具类解析）

        // 批量保存试题
        questionList.forEach(q -> {
            q.setKpId(kpId);
            q.setDifficulty(difficulty);
            q.setCreatorId(SecurityUtils.getUserId()); // 当前登录教师ID
            q.setStatus(1);
        });
        return Result.success(questionService.saveBatch(questionList));
    }

    // 生成在线测评试卷（论文3.2.2学生端需求）
    @PostMapping("/teacher/exam/create")
    public Result<Long> createExam(@RequestBody ExamCreateDTO dto) {
        // 1. 创建试卷主表（新增Exam实体）
        Exam exam = new Exam();
        exam.setTitle(dto.getTitle());
        exam.setKpId(dto.getKpId());
        exam.setCreatorId(SecurityUtils.getUserId());
        exam.setStartTime(dto.getStartTime());
        exam.setEndTime(dto.getEndTime());
        examMapper.insert(exam);

        // 2. 按知识点+难度随机抽取试题
        List<Question> questionList = questionMapper.selectList(
                new LambdaQueryWrapper<Question>()
                        .eq(Question::getKpId, dto.getKpId())
                        .eq(Question::getDifficulty, dto.getDifficulty())
                        .eq(Question::getStatus, 1)
                        .last("LIMIT " + dto.getQuestionCount())
        );

        // 3. 关联试卷-试题（新增ExamQuestion关联表）
        List<ExamQuestion> examQuestionList = questionList.stream().map(q -> {
            ExamQuestion eq = new ExamQuestion();
            eq.setExamId(exam.getExamId());
            eq.setQuestionId(q.getQuestionId());
            eq.setScore(dto.getSingleScore()); // 每题分值
            return eq;
        }).collect(Collectors.toList());

        //
        examQuestionService.saveBatch(examQuestionList);

        return Result.success(exam.getExamId()); // 返回试卷ID，供学生参与测评
    }
}