package com.example.gestion_clientes.persistence.repository;

import com.example.gestion_clientes.persistence.entity.MascotaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MascotaRepository extends JpaRepository<MascotaEntity, Long> {
}
