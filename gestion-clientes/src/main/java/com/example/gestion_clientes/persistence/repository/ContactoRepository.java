package com.example.gestion_clientes.persistence.repository;

import com.example.gestion_clientes.persistence.entity.ContactoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactoRepository extends JpaRepository<ContactoEntity, Long> {
}
