package com.hospitalsystem.project.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDateTime;
@Getter
@Setter
@ToString
@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patients patientId;
    @ManyToOne
    @JoinColumn(name= "doctor_id")
    private Doctors doctorId;
    @Column(name = "date_time")
    private LocalDateTime dateTime;

}
