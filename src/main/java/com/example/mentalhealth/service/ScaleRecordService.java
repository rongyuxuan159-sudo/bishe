package com.example.mentalhealth.service;

import com.example.mentalhealth.common.Result;
import com.example.mentalhealth.dto.ScaleSubmitRequest;

public interface ScaleRecordService {
    Result submitScale(ScaleSubmitRequest request);
    Result getHighRiskRecords(Integer page, Integer size);
}
