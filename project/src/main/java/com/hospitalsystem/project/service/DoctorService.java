package com.hospitalsystem.project.service;
import com.hospitalsystem.project.dto.request.DoctorRequest;
import com.hospitalsystem.project.dto.response.DoctorResponse;
import java.util.List;

public interface DoctorService {
    String create(DoctorRequest doctorRequest);
    String update(Long id, DoctorRequest doctorRequest);
    String delete(Long id);
    DoctorResponse getById(Long id);
    List<DoctorResponse> getAll();
}
