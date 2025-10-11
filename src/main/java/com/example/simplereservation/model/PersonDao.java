package com.example.simplereservation.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonDao extends JpaRepository<Person, Long> {
    Optional<Person> findByUserName(String username);
}
