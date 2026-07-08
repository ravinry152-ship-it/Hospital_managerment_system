package com.hospitalsystem.project.service.impl;
import com.hospitalsystem.project.dto.request.MedicalRecordRequest;
import com.hospitalsystem.project.dto.response.MedicalRecordResponse;
import com.hospitalsystem.project.model.Appointment;
import com.hospitalsystem.project.model.MedicalRecord;
import com.hospitalsystem.project.repository.AppointmentRepository;
import com.hospitalsystem.project.repository.MedicalRecordRepository;
import com.hospitalsystem.project.service.MedicalRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class MedicalRecordImpl implements MedicalRecordService {
    @Autowired
    private final MedicalRecordRepository medicalRecordRepository;
    private final AppointmentRepository appointmentRepository;
    public MedicalRecordImpl(MedicalRecordRepository medicalRecordRepository, AppointmentRepository appointmentRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public String create(MedicalRecordRequest medicalRecordRequest) {
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setDiagnosis(medicalRecordRequest.getDiagnosis());
        medicalRecord.setTreatment(medicalRecordRequest.getTreatment());
        Appointment appointment = appointmentRepository.findById(Long.valueOf(medicalRecordRequest.getAppointment()))
                .orElseThrow(() -> new RuntimeException("រកមិនឃើញទិន្នន័យទេ ID: " ));
        medicalRecord.setAppointment(appointment);                
        medicalRecordRepository.save(medicalRecord);
        return "Created data successfully";
    }

    @Override
    public String update(Long id, MedicalRecordRequest medicalRecordRequest) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("រកមិនឃើញទិន្នន័យទេ ID: " ));
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setDiagnosis(medicalRecordRequest.getDiagnosis());
        medicalRecord.setTreatment(medicalRecordRequest.getTreatment());
        Appointment appointments = appointmentRepository.findById(Long.valueOf(medicalRecordRequest.getAppointment()))
                .orElseThrow(() -> new RuntimeException("រកមិនឃើញទិន្នន័យទេ ID: " ));
        medicalRecord.setAppointment(appointments);
        medicalRecordRepository.save(medicalRecord);
        return "Update data successfully";
        
    }

    @Override
    public String delete(Long id) {
        appointmentRepository.deleteById(Long.valueOf(id));
        return "Delete data successfully";
    }

    @Override
    public MedicalRecordResponse getById(Long id) {

        MedicalRecord medicalRecord = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("រកមិនឃើញទិន្នន័យ ID: " + id));

        MedicalRecordResponse response = new MedicalRecordResponse();

        response.setId(medicalRecord.getId());
        response.setDiagnosis(medicalRecord.getDiagnosis());
        response.setTreatment(medicalRecord.getTreatment());
        response.setVisiteDate(medicalRecord.getVisiteDate());

        if (medicalRecord.getAppointment() != null) {
            response.setAppointment(
                    String.valueOf(medicalRecord.getAppointment().getId())
            );
        }

        return response;
    }


    @Override
    public List<MedicalRecordResponse> getAll() {
        List<MedicalRecord> m = medicalRecordRepository.findAll();
        return m.stream().map(this::mapToResponse)
                .collect(Collectors.toList());

    }
    private MedicalRecordResponse mapToResponse(MedicalRecord medicalRecord){
        MedicalRecordResponse response = new MedicalRecordResponse();
        response.setId(medicalRecord.getId());
        response.setDiagnosis(medicalRecord.getDiagnosis());
        response.setTreatment(medicalRecord.getTreatment());
        response.setVisiteDate(medicalRecord.getVisiteDate());
        return  response;
    }
}
