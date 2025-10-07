package com.example.simplereservation.model;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TimeSlotDao extends JpaRepository<TimeSlot,Long> {
}
