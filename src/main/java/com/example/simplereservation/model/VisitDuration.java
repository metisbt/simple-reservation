package com.example.simplereservation.model;

import lombok.Getter;

@Getter
public enum VisitDuration {
    THIRTY_MINUTES(30),
    ONE_HOUR(60);

    private final int minutes;

    VisitDuration(int minutes) {
        this.minutes = minutes;
    }

    public int getMinutes() {
        return minutes;
    }
}
