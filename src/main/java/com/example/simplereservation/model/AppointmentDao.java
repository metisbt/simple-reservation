package com.example.simplereservation.model;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentDao extends JpaRepository<Appointment, Long> {
}
