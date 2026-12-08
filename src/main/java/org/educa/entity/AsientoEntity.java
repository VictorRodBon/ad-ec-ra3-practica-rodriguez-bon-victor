package org.educa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "asiento")
public class AsientoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_asiento")
    private Integer idAsiento;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="id_avion")
    private AvionEntity avion;
    @Column(name = "cod_asiento")
    private String codAsiento;
    @Column(name = "clase")
    private ClaseAsiento clase;
    @Column(name = "suplemento")
    private BigDecimal suplemento;
}


