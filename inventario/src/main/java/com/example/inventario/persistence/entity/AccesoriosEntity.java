package com.example.inventario.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@DiscriminatorValue("ACCESORIOS")
public class AccesoriosEntity extends ProductoEntity{

    @Column(name = "TIPO_ACCESORIO")
    private String tipoAccesorio;
}
