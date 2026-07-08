package com.hospitalsystem.project.service.impl;
import com.hospitalsystem.project.dto.request.DepartmentRequest;
import com.hospitalsystem.project.dto.response.DepartmentResponse;
import com.hospitalsystem.project.model.Department;
import com.hospitalsystem.project.model.Doctors;
import com.hospitalsystem.project.repository.DepartmentRepository;
import com.hospitalsystem.project.service.DepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DepartmentImpl  implements DepartmentService {
    @Autowired
    private final DepartmentRepository departmentRepository;

    public DepartmentImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }
    @Override
    public String create(DepartmentRequest departmentRequest) {
        log.info("create new department Data");
        Department department = new Department();
        department.setDepartmentName(departmentRequest.getDepartmentName());
        departmentRepository.save(department);
        return "Created data successfully";
    }

    @Override
    public String update(Long id, DepartmentRequest departmentRequest) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        department.setDepartmentName(departmentRequest.getDepartmentName());
        departmentRepository.save(department);
        return "Update data successfully";
    }

    @Override
    public String delete(Long id) {
        log.info("delete department Data");
        departmentRepository.deleteById(id);
        return " Delete data successfully";
    }

    @Override
    public DepartmentResponse getByID(Long id) {
        log.info("get data byID");
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        DepartmentResponse response = new DepartmentResponse();
        response.setDepartmentName(department.getDepartmentName());
        response.setId(department.getId());
        return response;
    }

    @Override
    public List<DepartmentResponse> getAll() {
        List<Department> departments = departmentRepository.findAll();

        return departments.stream().map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    private DepartmentResponse mapToResponse(Department department){
        DepartmentResponse response = new DepartmentResponse();
        response.setDepartmentName(department.getDepartmentName());
        response.setId(department.getId());
        return  response;
    }
}
