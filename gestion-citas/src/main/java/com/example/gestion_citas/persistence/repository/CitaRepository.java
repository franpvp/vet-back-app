package com.example.gestion_citas.persistence.repository;

import com.example.gestion_citas.persistence.entity.CitaEntity;
import com.example.gestion_citas.persistence.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CitaRepository extends JpaRepository<CitaEntity, Long> {

}