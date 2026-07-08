package com.hospitalsystem.project.service.impl;
import com.hospitalsystem.project.dto.request.DoctorRequest;
import com.hospitalsystem.project.dto.response.DoctorResponse;
import com.hospitalsystem.project.model.Department;
import com.hospitalsystem.project.model.Doctors;
import com.hospitalsystem.project.repository.DepartmentRepository;
import com.hospitalsystem.project.repository.DoctorRepository;
import com.hospitalsystem.project.service.DoctorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DoctorImpl implements DoctorService {
    @Autowired
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    // កែប្រែ Constructor ឲ្យទទួលយក Repository ទាំងពីរ
    public DoctorImpl(DoctorRepository doctorRepository, DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public String create(DoctorRequest doctorRequest) {
        log.info("Create new doctor");

        Doctors doctors = new Doctors();
        doctors.setFullName(doctorRequest.getFullName());
        doctors.setGender(doctorRequest.getGender());
        doctors.setPhoneNumber(doctorRequest.getPhoneNumber());
        doctors.setEmail(doctorRequest.getEmail());
        doctors.setSpecialization(doctorRequest.getSpecialization());
        Department department = departmentRepository.findById(doctorRequest.getDepartmentID())
                .orElseThrow(() -> new RuntimeException("រកមិនឃើញដេប៉ាតឺម៉ង់ ID: " ));

        doctors.setDepartment(department);

        doctorRepository.save(doctors);

        return "Created data successfully";
    }

    @Override
    public String update(Long id, DoctorRequest doctorRequest) {

        log.info("Update doctor");

        Doctors doctors = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));

        doctors.setFullName(doctorRequest.getFullName());
        doctors.setGender(doctorRequest.getGender());
        doctors.setPhoneNumber(doctorRequest.getPhoneNumber());
        doctors.setEmail(doctorRequest.getEmail());
        doctors.setSpecialization(doctorRequest.getSpecialization());
        Department department = departmentRepository.findById(doctorRequest.getDepartmentID())
                .orElseThrow(() -> new RuntimeException("រកមិនឃើញដេប៉ាតឺម៉ង់ ID: " ));

        doctors.setDepartment(department);


        doctorRepository.save(doctors);

        return "Updated data successfully";
    }

    @Override
    public String delete(Long id) {

        doctorRepository.deleteById(id);

        return "Deleted data successfully";
    }

    @Override
    public DoctorResponse getById(Long id) {

        log.info("Get doctor by id");

        Doctors doctors = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));

        DoctorResponse response = new DoctorResponse();

        response.setId(doctors.getId());
        response.setFullName(doctors.getFullName());
        response.setGender(doctors.getGender());
        response.setPhoneNumber(doctors.getPhoneNumber());
        response.setEmail(doctors.getEmail());
        response.setSpecialization(doctors.getSpecialization());
        response.setDepartmentId(doctors.getDepartment().getId());

        return response;
    }

    @Override
    public List<DoctorResponse> getAll() {

        List<Doctors> doctors = doctorRepository.findAll();

        return doctors.stream().map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private DoctorResponse mapToResponse(Doctors doctors) {

        DoctorResponse response = new DoctorResponse();

        response.setId(doctors.getId());
        response.setFullName(doctors.getFullName());
        response.setGender(doctors.getGender());
        response.setPhoneNumber(doctors.getPhoneNumber());
        response.setEmail(doctors.getEmail());
        response.setSpecialization(doctors.getSpecialization());
        if (doctors.getDepartment() != null) {
            response.setDepartmentId(doctors.getDepartment().getId());
            response.setDepartmentName(doctors.getDepartment().getDepartmentName());
        }

        return response;
    }
}