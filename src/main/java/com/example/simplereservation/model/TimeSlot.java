package com.example.simplereservation.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
public class TimeSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private Boolean booked = false;

    @ManyToOne
    private Person doctor;

    @Enumerated(EnumType.STRING)
    private VisitDuration visitDuration;
}
