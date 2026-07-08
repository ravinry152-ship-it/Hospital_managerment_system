package com.hospitalsystem.project.dto.request;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hospitalsystem.project.model.Appointment;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MedicalRecordRequest {
   @JsonProperty("appointment_id")
    private String appointment;
    @JsonProperty("diagnosis")
    private String diagnosis;
    @JsonProperty("treatment")
    private String treatment;
}
