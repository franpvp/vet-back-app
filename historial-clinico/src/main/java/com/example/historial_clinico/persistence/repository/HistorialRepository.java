package com.example.historial_clinico.persistence.repository;

import com.example.historial_clinico.persistence.entity.HistorialEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistorialRepository extends JpaRepository<HistorialEntity, Long> {
}
