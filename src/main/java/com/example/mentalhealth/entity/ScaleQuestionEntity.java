package com.example.mentalhealth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("scale_question")
public class ScaleQuestionEntity {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String scaleType;
    private Integer questionNo;
    private String title;
    private String options;

    public ScaleQuestionEntity() {
    }

    public ScaleQuestionEntity(Long id, String scaleType, Integer questionNo, String title, String options) {
        this.id = id;
        this.scaleType = scaleType;
        this.questionNo = questionNo;
        this.title = title;
        this.options = options;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getScaleType() {
        return scaleType;
    }

    public void setScaleType(String scaleType) {
        this.scaleType = scaleType;
    }

    public Integer getQuestionNo() {
        return questionNo;
    }

    public void setQuestionNo(Integer questionNo) {
        this.questionNo = questionNo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOptions() {
        return options;
    }

    public void setOptions(String options) {
        this.options = options;
    }
}
