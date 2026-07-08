package com.hospitalsystem.project.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
@Getter
@Setter
@ToString
@Entity
public class Patients {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name= "full_name")
    private String FullName;
    @Column(name= "gender")
    private String gender;
    @Column(name = "date_of_birth")
    private String date_of_birth;
    @Column(name= " phone_number")
    private String phone_number;
    @Column(name="address")
    private String address;
    @Column(name = "blood_type")
    private String blood_type;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}

