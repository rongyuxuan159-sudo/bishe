package com.example.mentalhealth.dto;

public class ScaleSubmitRequest {
    private String scaleType;
    private String answers;

    public String getScaleType() {
        return scaleType;
    }

    public void setScaleType(String scaleType) {
        this.scaleType = scaleType;
    }

    public String getAnswers() {
        return answers;
    }

    public void setAnswers(String answers) {
        this.answers = answers;
    }
}
