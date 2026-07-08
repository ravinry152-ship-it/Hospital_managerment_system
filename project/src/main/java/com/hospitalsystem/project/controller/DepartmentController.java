package com.hospitalsystem.project.controller;
import com.hospitalsystem.project.dto.request.DepartmentRequest;
import com.hospitalsystem.project.dto.response.DepartmentResponse;
import com.hospitalsystem.project.dto.response.DoctorResponse;
import com.hospitalsystem.project.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/department")
@RequiredArgsConstructor
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;
    @PostMapping
    public ResponseEntity<Object> create(@RequestBody DepartmentRequest departmentRequest){
        log.info("Create book with request: {}", departmentRequest);
        departmentService.create(departmentRequest);
        return ResponseEntity.ok().build();

    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody DepartmentRequest departmentRequest){
        log.info("update doctor with request: {}", departmentRequest);
        departmentService.update(id, departmentRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object>delete(@PathVariable Long id){
        log.info("delete doctor with request: {}", id);
        departmentService.delete(id);
        return ResponseEntity.ok("Delete Success");
    }

    @GetMapping
    public ResponseEntity<List<DepartmentResponse>> getAllBooks() {
        log.info("Get all book");
        List<DepartmentResponse> department = departmentService.getAll();
        return ResponseEntity.ok(department);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponse> getBookById(@PathVariable Long id) {
        log.info("Get todo by id: {}", id);
        DepartmentResponse de = departmentService.getByID(id);
        return ResponseEntity.ok(de);
    }
}
