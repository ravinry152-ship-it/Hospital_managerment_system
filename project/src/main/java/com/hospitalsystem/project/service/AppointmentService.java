package com.hospitalsystem.project.service;
import com.hospitalsystem.project.dto.request.AppointmentRequest;
import com.hospitalsystem.project.dto.response.AppointmentResponse;
import java.util.List;

public interface AppointmentService {
    String create(AppointmentRequest appointmentRequest);
    String update(Long id, AppointmentRequest appointmentRequest);
    String delete(Long id);
    AppointmentResponse findByID(Long id);
    List<AppointmentResponse>findAll();
}
