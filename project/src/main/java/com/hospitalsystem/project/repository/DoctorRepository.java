package com.hospitalsystem.project.repository;
import com.hospitalsystem.project.model.Doctors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository  extends JpaRepository<Doctors , Long> {
}
