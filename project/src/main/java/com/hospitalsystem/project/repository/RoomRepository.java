package com.hospitalsystem.project.repository;

import com.hospitalsystem.project.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
