package com.hospitalsystem.project.controller;
import com.hospitalsystem.project.dto.request.MedicalRecordRequest;
import com.hospitalsystem.project.dto.response.MedicalRecordResponse;
import com.hospitalsystem.project.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/record")
@RequiredArgsConstructor
public class MedicalRecordController {
    @Autowired
    private MedicalRecordService medicalRecordService;
    @PostMapping
    public ResponseEntity<Object> createBook(@RequestBody MedicalRecordRequest medicalRecordRequest){
        log.info("Create book with request: {}", medicalRecordRequest);
        medicalRecordService.create(medicalRecordRequest);
        return ResponseEntity.ok().build();

    }

    @PutMapping
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody MedicalRecordRequest medicalRecordRequest){
        log.info("update doctor with request: {}", medicalRecordRequest);
        medicalRecordService.update(id, medicalRecordRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object>delete(@PathVariable Long id, @RequestBody MedicalRecordRequest medicalRecordRequest){
        log.info("delete doctor with request: {}", medicalRecordRequest);
        medicalRecordService.delete(id);
        return ResponseEntity.ok("Delete Success");
    }

    @GetMapping
    public ResponseEntity<List<MedicalRecordResponse>> getAllBooks() {
        log.info("Get all book");
        List<MedicalRecordResponse> m = medicalRecordService.getAll();
        return ResponseEntity.ok(m);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecordResponse> getBookById(@PathVariable Long id) {
        log.info("Get todo by id: {}", id);
        MedicalRecordResponse m = medicalRecordService.getById(id);
        return ResponseEntity.ok(m);
    }

}
