package org.educa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reservas")
public class ReservaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reserva")
    private Integer idReserva;
    @Column(name = "cod_reserva")
    private String codReserva;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente")
    private ClienteEntity cliente;
    @Column(name = "fec_reserva")
    private LocalDateTime fecReserva;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoReserva estado;
    @OneToMany(mappedBy = "reserva", cascade = CascadeType.ALL)
    private List<PasajeroEntity> pasajeros = new ArrayList<>();
}
