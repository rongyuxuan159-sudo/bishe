package com.example.mentalhealth.controller;

import com.example.mentalhealth.dto.ScaleSubmitRequest;
import com.example.mentalhealth.service.ScaleRecordService;
import com.example.mentalhealth.service.ScaleQuestionService;
import com.example.mentalhealth.common.Result;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/scale")
@Validated
public class ScaleRecordController {

    @Autowired
    private ScaleRecordService scaleRecordService;

    @Autowired
    private ScaleQuestionService scaleQuestionService;

    @PostMapping("/submit")
    public Result submitScale(@Valid @RequestBody ScaleSubmitRequest request) {
        return scaleRecordService.submitScale(request);
    }

    @GetMapping("/high-risk")
    public Result getHighRiskRecords(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        return scaleRecordService.getHighRiskRecords(page, size);
    }

    @GetMapping("/questions")
    public Result getScaleQuestions(@RequestParam String scaleType) {
        return Result.success(scaleQuestionService.getQuestionsByScaleType(scaleType));
    }
}
