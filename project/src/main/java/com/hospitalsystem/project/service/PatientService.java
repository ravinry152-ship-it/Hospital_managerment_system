package com.hospitalsystem.project.service;

import com.hospitalsystem.project.dto.request.PatientRequest;
import com.hospitalsystem.project.dto.response.PatientResponse;

import java.util.List;

public interface PatientService {
    String create(PatientRequest patientRequest);
    String update(Long id, PatientRequest patientRequest);
    String delete(Long id);
     PatientResponse getById(Long id);
    List<PatientResponse> getAll();
}


