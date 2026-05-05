package com.example.mentalhealth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mentalhealth.common.Result;
import com.example.mentalhealth.dto.ScaleSubmitRequest;
import com.example.mentalhealth.entity.ScaleRecordEntity;
import com.example.mentalhealth.mapper.ScaleRecordMapper;
import com.example.mentalhealth.service.ScaleRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScaleRecordServiceImpl implements ScaleRecordService {

    @Autowired
    private ScaleRecordMapper scaleRecordMapper;

    @Override
    public Result submitScale(ScaleSubmitRequest request) {
        // 匿名用户提交测评
        String username = "匿名用户";
        Long userId = 0L; // 匿名用户ID

        // 解析答案并计算总分
        int totalScore = calculateScore(request.getScaleType(), request.getAnswers());

        // 判定风险等级
        String riskLevel = determineRiskLevel(request.getScaleType(), totalScore);

        // 保存记录
        ScaleRecordEntity record = new ScaleRecordEntity();
        record.setUserId(userId);
        record.setUserName(username);
        record.setScaleType(request.getScaleType());
        record.setTotalScore(totalScore);
        record.setRiskLevel(riskLevel);
        record.setAnswers(request.getAnswers());
        record.setCreateTime(LocalDateTime.now());
        record.setUpdateTime(LocalDateTime.now());

        scaleRecordMapper.insert(record);

        return Result.success(record);
    }

    @Override
    public Result getHighRiskRecords(Integer page, Integer size) {
        // 分页查询高风险记录
        Page<ScaleRecordEntity> pageInfo = new Page<>(page, size);
        LambdaQueryWrapper<ScaleRecordEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(ScaleRecordEntity::getRiskLevel, "中度", "重度");
        queryWrapper.orderByDesc(ScaleRecordEntity::getCreateTime);

        Page<ScaleRecordEntity> resultPage = scaleRecordMapper.selectPage(pageInfo, queryWrapper);

        // 对敏感信息进行脱敏处理
        List<ScaleRecordEntity> records = resultPage.getRecords().stream().map(record -> {
            // 脱敏处理：保留姓，名用*替代
            String originalName = record.getUserName();
            if (originalName != null && originalName.length() > 1) {
                String maskedName = originalName.substring(0, 1) + "*";
                record.setUserName(maskedName);
            }
            return record;
        }).collect(Collectors.toList());

        resultPage.setRecords(records);

        return Result.success(resultPage);
    }

    /**
     * 计算测评总分
     * 根据不同量表类型和答案计算总分
     */
    private int calculateScore(String scaleType, String answers) {
        try {
            // 解析答案JSON数组
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            java.util.List<Integer> answerList = mapper.readValue(answers, java.util.List.class);
            
            // 根据不同量表类型计算总分
            if ("SCL-90".equals(scaleType)) {
                // SCL-90 计分规则：每个项目采用 5 级评分制（1-5分），总分 = 各项目得分之和
                return answerList.stream().mapToInt(Integer::intValue).sum();
            } else if ("青少年抑郁自评量表".equals(scaleType)) {
                // 青少年抑郁自评量表计分规则：每个项目采用 4 级评分制（0-3分），总分 = 各项目得分之和
                return answerList.stream().mapToInt(Integer::intValue).sum();
            } else if ("学习压力评估量表".equals(scaleType)) {
                // 学习压力评估量表计分规则：每个项目采用 5 级评分制（1-5分），总分 = 各项目得分之和
                return answerList.stream().mapToInt(Integer::intValue).sum();
            } else if ("焦虑自评量表".equals(scaleType)) {
                // 焦虑自评量表计分规则：每个项目采用 4 级评分制（1-4分），总分 = 各项目得分之和
                return answerList.stream().mapToInt(Integer::intValue).sum();
            } else if ("睡眠质量评估量表".equals(scaleType)) {
                // 睡眠质量评估量表计分规则：每个项目采用 5 级评分制（0-4分），总分 = 各项目得分之和
                return answerList.stream().mapToInt(Integer::intValue).sum();
            } else if ("人际关系评估量表".equals(scaleType)) {
                // 人际关系评估量表计分规则：每个项目采用 5 级评分制（1-5分），总分 = 各项目得分之和
                return answerList.stream().mapToInt(Integer::intValue).sum();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * 判定风险等级
     * 根据不同量表类型和总分判定风险等级
     */
    private String determineRiskLevel(String scaleType, int totalScore) {
        // SCL-90 风险等级判定：
        // 总分 < 160 为正常
        // 160 ≤ 总分 < 200 为轻度
        // 200 ≤ 总分 < 250 为中度
        // 总分 ≥ 250 为重度
        if ("SCL-90".equals(scaleType)) {
            if (totalScore < 160) {
                return "正常";
            } else if (totalScore < 200) {
                return "轻度";
            } else if (totalScore < 250) {
                return "中度";
            } else {
                return "重度";
            }
        } 
        // 青少年抑郁自评量表风险等级判定：
        // 总分 < 53 为正常
        // 53 ≤ 总分 < 63 为轻度
        // 63 ≤ 总分 < 73 为中度
        // 总分 ≥ 73 为重度
        else if ("青少年抑郁自评量表".equals(scaleType)) {
            if (totalScore < 53) {
                return "正常";
            } else if (totalScore < 63) {
                return "轻度";
            } else if (totalScore < 73) {
                return "中度";
            } else {
                return "重度";
            }
        }
        // 学习压力评估量表风险等级判定：
        // 总分 < 30 为正常
        // 30 ≤ 总分 < 45 为轻度
        // 45 ≤ 总分 < 60 为中度
        // 总分 ≥ 60 为重度
        else if ("学习压力评估量表".equals(scaleType)) {
            if (totalScore < 30) {
                return "正常";
            } else if (totalScore < 45) {
                return "轻度";
            } else if (totalScore < 60) {
                return "中度";
            } else {
                return "重度";
            }
        }
        // 焦虑自评量表风险等级判定：
        // 总分 < 50 为正常
        // 50 ≤ 总分 < 60 为轻度
        // 60 ≤ 总分 < 70 为中度
        // 总分 ≥ 70 为重度
        else if ("焦虑自评量表".equals(scaleType)) {
            if (totalScore < 50) {
                return "正常";
            } else if (totalScore < 60) {
                return "轻度";
            } else if (totalScore < 70) {
                return "中度";
            } else {
                return "重度";
            }
        }
        // 睡眠质量评估量表风险等级判定：
        // 总分 < 8 为正常
        // 8 ≤ 总分 < 16 为轻度
        // 16 ≤ 总分 < 24 为中度
        // 总分 ≥ 24 为重度
        else if ("睡眠质量评估量表".equals(scaleType)) {
            if (totalScore < 8) {
                return "正常";
            } else if (totalScore < 16) {
                return "轻度";
            } else if (totalScore < 24) {
                return "中度";
            } else {
                return "重度";
            }
        }
        // 人际关系评估量表风险等级判定：
        // 总分 < 30 为正常
        // 30 ≤ 总分 < 45 为轻度
        // 45 ≤ 总分 < 60 为中度
        // 总分 ≥ 60 为重度
        else if ("人际关系评估量表".equals(scaleType)) {
            if (totalScore < 30) {
                return "正常";
            } else if (totalScore < 45) {
                return "轻度";
            } else if (totalScore < 60) {
                return "中度";
            } else {
                return "重度";
            }
        }
        return "正常";
    }
}
