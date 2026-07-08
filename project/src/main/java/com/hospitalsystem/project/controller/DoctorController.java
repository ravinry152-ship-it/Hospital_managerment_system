package com.hospitalsystem.project.controller;
import com.hospitalsystem.project.dto.request.DoctorRequest;
import com.hospitalsystem.project.dto.response.DoctorResponse;
import com.hospitalsystem.project.service.DoctorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/doctor")
@RequiredArgsConstructor
public class DoctorController {
    @Autowired
    private DoctorService doctorService;
    @PostMapping
    public ResponseEntity<Object> createBook(@RequestBody DoctorRequest doctorRequest){
        log.info("Create book with request: {}", doctorRequest);
        doctorService.create(doctorRequest);
        return ResponseEntity.ok().build();

    }

    @PutMapping
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody DoctorRequest doctorRequest){
        log.info("update doctor with request: {}", doctorRequest);
        doctorService.update(id, doctorRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object>delete(@PathVariable Long id ){
        log.info("delete doctor with request: {}", id);
        doctorService.delete(id);
        return ResponseEntity.ok("Delete Success");
    }

    @GetMapping
    public ResponseEntity<List<DoctorResponse>> getAllBooks() {
        log.info("Get all book");
        List<DoctorResponse> books = doctorService.getAll();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponse> getBookById(@PathVariable Long id) {
        log.info("Get todo by id: {}", id);
        DoctorResponse todoResponse = doctorService.getById(id);
        return ResponseEntity.ok(todoResponse);
    }

}
