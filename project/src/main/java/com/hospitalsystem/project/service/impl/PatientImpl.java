package com.hospitalsystem.project.service.impl;
import com.hospitalsystem.project.dto.request.PatientRequest;
import com.hospitalsystem.project.dto.response.PatientResponse;
import com.hospitalsystem.project.model.Patients;
import com.hospitalsystem.project.repository.PatientRepository;
import com.hospitalsystem.project.service.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PatientImpl  implements PatientService {
    final  private PatientRepository patientRepository;

    public PatientImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public String create(PatientRequest patientRequest) {
        log.info("Create Patient{}:");
        Patients patients = new Patients();
        patients.setFullName(patientRequest.getFullName());
        patients.setGender(patientRequest.getGender());
        patients.setDate_of_birth(patientRequest.getDate_of_birth());
        patients.setAddress(patientRequest.getAddress());
        patients.setBlood_type(patientRequest.getBlood_type());
        patients.setPhone_number(patientRequest.getPhone_number());
        patientRepository.save(patients);
        return "Created data successfully";

    }

    @Override
    public String update(Long id, PatientRequest patientRequest) {
        log.info("Updating borrow record with id: {}");
        Patients patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
        patient.setFullName(patientRequest.getFullName());
        patient.setGender(patientRequest.getGender());
        patient.setDate_of_birth(patientRequest.getDate_of_birth());
        patient.setAddress(patientRequest.getAddress());
        patient.setBlood_type(patientRequest.getBlood_type());
        patient.setPhone_number(patientRequest.getPhone_number());
        patientRepository.save(patient);
        return "update  data successfully ";

    }

    @Override
    public String delete(Long id) {
      patientRepository.deleteById(id);
      return "Delete  data successfully";
    }

    @Override
    public PatientResponse getById(Long id) {
        Patients p = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        PatientResponse patientResponse = new PatientResponse();
        patientResponse.setFullName(p.getFullName());
        patientResponse.setGender(p.getGender());
        patientResponse.setDateOfBirth(p.getDate_of_birth());
        patientResponse.setAddress(p.getAddress());
        patientResponse.setBloodType(p.getBlood_type());
        patientResponse.setPhoneNumber(p.getPhone_number());
        return patientResponse;
    }

    @Override
    public List<PatientResponse> getAll() {
        log.info("Fetching all patients records");

        return patientRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList(); // កូដនេះដើរបានល្អឥតខ្ចោះហើយ!
    }

    private PatientResponse mapToResponse(Patients patient) {
        PatientResponse response = new PatientResponse();
        response.setId(patient.getId());
        response.setCreatedAt(patient.getCreatedAt());

        response.setFullName(patient.getFullName());
        response.setGender(patient.getGender());
        response.setDateOfBirth(patient.getDate_of_birth());
        response.setAddress(patient.getAddress());
        response.setBloodType(patient.getBlood_type());
        response.setPhoneNumber(patient.getPhone_number());
        return response;
    }

}
