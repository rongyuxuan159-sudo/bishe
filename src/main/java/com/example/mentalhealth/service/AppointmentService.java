package com.example.mentalhealth.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.mentalhealth.entity.Appointment;

import java.util.List;

public interface AppointmentService extends IService<Appointment> {
    List<Appointment> getAppointments();
    Appointment createAppointment(Appointment appointment);
    Appointment updateAppointmentStatus(Long id, String status);
}