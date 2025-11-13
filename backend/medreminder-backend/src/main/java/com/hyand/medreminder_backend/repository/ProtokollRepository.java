
package com.hyand.medreminder_backend.repository;

import com.hyand.medreminder_backend.entity.EinnahmeProtokoll;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProtokollRepository extends JpaRepository<EinnahmeProtokoll, Long> {
}