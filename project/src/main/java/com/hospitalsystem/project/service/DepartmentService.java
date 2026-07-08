package com.hospitalsystem.project.service;

import com.hospitalsystem.project.dto.request.DepartmentRequest;
import com.hospitalsystem.project.dto.response.DepartmentResponse;
import com.hospitalsystem.project.model.Department;

import java.util.List;

public interface DepartmentService {
    String create(DepartmentRequest departmentRequest);
    String update(Long id , DepartmentRequest departmentRequest);
    String delete(Long id);
    DepartmentResponse getByID(Long id);
    List<DepartmentResponse>getAll();
}
