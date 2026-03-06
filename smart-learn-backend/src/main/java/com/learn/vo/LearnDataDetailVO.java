package com.learn.vo;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class LearnDataDetailVO {
    private Map<String, Integer> dailyDuration; // 每日学习时长
    private Integer resourceViewCount;          // 资源浏览量
    private List<KpMasteryVO> kpMasteryList;    // 知识点掌握列表
}