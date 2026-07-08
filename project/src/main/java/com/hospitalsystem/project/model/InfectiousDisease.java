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
public class InfectiousDisease {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Patients patients;
    private String severity;
    private LocalDateTime dateTime;
    private String status;
    private String note;
}
