package com.hyand.medreminder_backend.repository;

import com.hyand.medreminder_backend.entity.Protokoll;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProtokollRepository extends JpaRepository<Protokoll, Long> {
}