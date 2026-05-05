package com.example.mentalhealth.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.mentalhealth.entity.ScaleQuestionEntity;
import com.example.mentalhealth.mapper.ScaleQuestionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ScaleQuestionService {

    @Autowired
    private ScaleQuestionMapper scaleQuestionMapper;

    public List<ScaleQuestionEntity> getQuestionsByScaleType(String scaleType) {
        LambdaQueryWrapper<ScaleQuestionEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ScaleQuestionEntity::getScaleType, scaleType);
        queryWrapper.orderByAsc(ScaleQuestionEntity::getQuestionNo);
        return scaleQuestionMapper.selectList(queryWrapper);
    }
}
