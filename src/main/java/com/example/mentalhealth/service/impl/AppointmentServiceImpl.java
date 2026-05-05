package com.example.mentalhealth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mentalhealth.entity.Appointment;
import com.example.mentalhealth.mapper.AppointmentMapper;
import com.example.mentalhealth.service.AppointmentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentServiceImpl extends ServiceImpl<AppointmentMapper, Appointment> implements AppointmentService {
    @Override
    public List<Appointment> getAppointments() {
        return list();
    }

    @Override
    public Appointment createAppointment(Appointment appointment) {
        appointment.setStatus("pending");
        appointment.setCreateTime(LocalDateTime.now());
        appointment.setUpdateTime(LocalDateTime.now());
        save(appointment);
        return appointment;
    }

    @Override
    public Appointment updateAppointmentStatus(Long id, String status) {
        Appointment appointment = getById(id);
        if (appointment != null) {
            appointment.setStatus(status);
            appointment.setUpdateTime(LocalDateTime.now());
            updateById(appointment);
        }
        return appointment;
    }
}