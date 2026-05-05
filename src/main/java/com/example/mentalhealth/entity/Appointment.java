package com.example.mentalhealth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("appointment")
public class Appointment {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String studentName;
    private String gender;
    private Integer age;
    private String phone;
    private LocalDateTime appointmentTime;
    private String consultationType;
    private String description;
    private String status; // pending, confirmed, completed, cancelled
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}