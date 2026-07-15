package com.hospitalsystem.project.service;

import com.hospitalsystem.project.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomService  extends JpaRepository<Room, Long> {
}
