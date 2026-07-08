package com.hospitalsystem.project.service.impl;
import com.hospitalsystem.project.dto.request.AppointmentRequest;
import com.hospitalsystem.project.dto.response.AppointmentResponse;
import com.hospitalsystem.project.model.Appointment;
import com.hospitalsystem.project.model.Doctors;
import com.hospitalsystem.project.model.Patients;
import com.hospitalsystem.project.repository.AppointmentRepository;
import com.hospitalsystem.project.repository.DoctorRepository;
import com.hospitalsystem.project.repository.PatientRepository;
import com.hospitalsystem.project.service.AppointmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class AppointmentImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentImpl(AppointmentRepository appointmentRepository,
                           DoctorRepository doctorRepository,
                           PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public String create(AppointmentRequest appointmentRequest) {
        Doctors doctor = doctorRepository.findById(appointmentRequest.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patients patient = patientRepository.findById(appointmentRequest.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Appointment appointment = new Appointment();
        appointment.setDoctorId(doctor);
        appointment.setPatientId(patient);
        appointment.setDateTime(LocalDateTime.now());
        appointmentRepository.save(appointment);
        return "Success";
    }

    @Override
    public String update(Long id, AppointmentRequest appointmentRequest) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));

        Doctors doctor = doctorRepository.findById(appointmentRequest.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patients patient = patientRepository.findById(appointmentRequest.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        appointment.setDoctorId(doctor);
        appointment.setPatientId(patient);

        appointmentRepository.save(appointment);
        return "Success";
    }

    @Override
    public String delete(Long id) {
        appointmentRepository.deleteById(id);
        return "Delete Success";
    }

    @Override
    public AppointmentResponse findByID(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        AppointmentResponse response = new AppointmentResponse();
        response.setId(appointment.getId());
        response.setDoctorID(appointment.getDoctorId().getId());
        response.setPatients_id(appointment.getPatientId().getId());
        response.setDateTime(appointment.getDateTime());

        response.setFullName(appointment.getDoctorId().getFullName());
        response.setFullName(appointment.getPatientId().getFullName());

        return response;
    }

    @Override
    public List<AppointmentResponse> findAll() {
        return appointmentRepository.findAll()
                .stream()
                .map(appointment -> {
                    AppointmentResponse response = new AppointmentResponse();
                    response.setId(appointment.getId());
                    response.setDoctorID(appointment.getDoctorId().getId());
                    response.setPatients_id(appointment.getPatientId().getId());
                    response.setDateTime(appointment.getDateTime());


                    response.setFullName(appointment.getDoctorId().getFullName());
                    response.setFullName(appointment.getPatientId().getFullName());

                    return response;
                })
                .toList();
    }
}