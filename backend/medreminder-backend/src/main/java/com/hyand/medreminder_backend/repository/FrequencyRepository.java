package com.hyand.medreminder_backend.repository;

import com.hyand.medreminder_backend.entity.Frequency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FrequencyRepository extends JpaRepository<Frequency, Long> {
    Optional<Frequency> findByName(String name);
}