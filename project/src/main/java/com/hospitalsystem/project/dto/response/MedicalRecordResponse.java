package com.hospitalsystem.project.dto.response;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hospitalsystem.project.model.Appointment;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDateTime;
@Getter
@Setter
@ToString
public class MedicalRecordResponse {
    private Long id;
    @JsonProperty("appointment")
    private String appointment;
    @JsonProperty("diagnosis")
    private String diagnosis;
    @JsonProperty("diagnosis")
    private String treatment;
    @JsonProperty("visiteDate")
    private LocalDateTime visiteDate;
}
