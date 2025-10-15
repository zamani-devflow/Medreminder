package com.hyand.medreminder_backend.repository;

import com.hyand.medreminder_backend.entity.Medikament;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedikamentRepository extends JpaRepository<Medikament, Long> {
}
