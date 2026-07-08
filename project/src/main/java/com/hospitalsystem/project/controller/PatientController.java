package com.hospitalsystem.project.controller;

import com.hospitalsystem.project.dto.request.PatientRequest;
import com.hospitalsystem.project.dto.response.PatientResponse;
import com.hospitalsystem.project.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor // បង្កើត constructor ឲ្យ private final fields ស្វ័យប្រវត្ត
public class PatientController {

    private final PatientService patientService; // ប្រើប្រាស់ final តាមស្តង់ដា Clean Code

    @PostMapping
    public ResponseEntity<String> create(@RequestBody PatientRequest patientRequest) {
        log.info("Creating patient with request: {}", patientRequest);
        String response = patientService.create(patientRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED); // បោះ HTTP 201 ត្រឡប់ទៅវិញ
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @RequestBody PatientRequest patientRequest) {
        log.info("Updating patient id: {} with request: {}", id, patientRequest);
        String response = patientService.update(id, patientRequest);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) { // លុប PatientRequest ដែលមិនប្រើចេញ
        log.info("Deleting patient id: {}", id);
        String response = patientService.delete(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<PatientResponse>> getAll() { // កែឈ្មោះពី getAllBooks មក getAll
        log.info("Fetching all patients");
        List<PatientResponse> patients = patientService.getAll();
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> getById(@PathVariable Long id) {
        log.info("Fetching patient by id: {}", id);
        PatientResponse patientResponse = patientService.getById(id);
        return ResponseEntity.ok(patientResponse);
    }
}