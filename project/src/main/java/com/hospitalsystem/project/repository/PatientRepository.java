package com.hospitalsystem.project.repository;

import com.hospitalsystem.project.model.Patients;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository  extends JpaRepository<Patients , Long> {

}
