package com.example.mentalhealth.controller;

import com.example.mentalhealth.entity.Appointment;
import com.example.mentalhealth.service.AppointmentService;
import com.example.mentalhealth.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/list")
    public Result getAppointments() {
        List<Appointment> appointments = appointmentService.getAppointments();
        return Result.success(appointments);
    }

    @PostMapping("/create")
    public Result createAppointment(@RequestBody Appointment appointment) {
        Appointment createdAppointment = appointmentService.createAppointment(appointment);
        return Result.success(createdAppointment);
    }

    @PutMapping("/update-status/{id}")
    public Result updateAppointmentStatus(@PathVariable Long id, @RequestParam String status) {
        Appointment updatedAppointment = appointmentService.updateAppointmentStatus(id, status);
        return Result.success(updatedAppointment);
    }
}