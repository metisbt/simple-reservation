package com.example.simplereservation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "user name is required")
    @Column(unique = true)
    private String userName;

    @NotNull(message = "cell number is required")
    private Long cellNumber;

    @NotNull(message = "user type is required")
    @Enumerated(EnumType.STRING)
    private PersonType type;

    private Boolean isActive = true;
}
