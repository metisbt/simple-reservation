package com.example.simplereservation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.UniqueElements;


@Data
@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id;

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "user name is required")
    @UniqueElements
    private String userName;

    @NotNull(message = "cell number is required")
    private Long cellNumber;

    @NotNull(message = "user type is required")
    private PersonType type;

    private Boolean isActive;
}
