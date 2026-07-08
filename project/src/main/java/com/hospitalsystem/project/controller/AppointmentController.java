package com.hospitalsystem.project.controller;
import com.hospitalsystem.project.dto.request.AppointmentRequest;
import com.hospitalsystem.project.dto.response.AppointmentResponse;
import com.hospitalsystem.project.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/appiontment")
@RequiredArgsConstructor
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;
    @PostMapping
    public ResponseEntity<Object> create(@RequestBody AppointmentRequest appointmentRequest){
        log.info("Create book with request: {}", appointmentRequest);
        appointmentService.create(appointmentRequest);
        return ResponseEntity.ok().build();

    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody AppointmentRequest appointmentRequest){
        log.info("update doctor with request: {}", appointmentRequest);
        appointmentService.update(id, appointmentRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object>delete(@PathVariable Long id){
        log.info("delete doctor with request: ");
        appointmentService.delete(id);
        return ResponseEntity.ok("Delete Success");

    }

    @GetMapping
    public ResponseEntity<List<AppointmentResponse>> getAllBooks() {
        log.info("Get all book");
        List<AppointmentResponse> books = appointmentService.findAll();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponse> getBookById(@PathVariable Long id) {
        log.info("Get todo by id: {}", id);
        AppointmentResponse todoResponse = appointmentService.findByID(id);
        return ResponseEntity.ok(todoResponse);
    }
}
