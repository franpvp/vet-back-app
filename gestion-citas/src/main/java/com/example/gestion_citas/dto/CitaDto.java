package com.example.gestion_citas.dto;

import com.example.gestion_citas.persistence.entity.ClienteEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CitaDto {

    private Long id;
    private ClienteEntity clienteEntity;
}
