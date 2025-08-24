package com.example.inventario.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@DiscriminatorValue("MEDICAMENTO")
@Table(name = "MEDICAMENTOS")
public class MedicamentoEntity extends ProductoEntity{

    @Column(name = "NOMBRE")
    private String nombreLaboratorio;
    @Column(name = "FECHA_VENCIMIENTO")
    private Double fechaVencimiento;

}
