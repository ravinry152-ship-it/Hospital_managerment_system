package com.hospitalsystem.project.service;
import com.hospitalsystem.project.dto.request.DoctorRequest;
import com.hospitalsystem.project.dto.request.MedicalRecordRequest;
import com.hospitalsystem.project.dto.response.DoctorResponse;
import com.hospitalsystem.project.dto.response.MedicalRecordResponse;
import java.util.List;

public interface MedicalRecordService {
    String create(MedicalRecordRequest medicalRecordRequest);
    String update(Long id,MedicalRecordRequest medicalRecordRequest );
    String delete(Long id);
    MedicalRecordResponse getById(Long id);
    List<MedicalRecordResponse> getAll();
}
