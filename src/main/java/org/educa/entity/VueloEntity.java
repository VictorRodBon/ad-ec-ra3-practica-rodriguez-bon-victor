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
@Table(name = "vuelos")
public class VueloEntity {
    // TODO: relaciones
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vuelo")
    private Integer idVuelo;
    @Column(name = "num_vuelo")
    private String numVuelo;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_origen")
    private AeropuertoEntity origen;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_destino")
    private AeropuertoEntity destino;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_avion")
    private AvionEntity avion;
    @Column(name = "fec_salida")
    private LocalDateTime fecSalida;
    @Column(name = "fec_llegada")
    private LocalDateTime fecLlegada;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoVuelo estado;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "asignacion_tripulacion",
            joinColumns = @JoinColumn(name = "id_vuelo"),          // FK hacia vuelos
            inverseJoinColumns = @JoinColumn(name = "id_empleado") // FK hacia tripulacion
    )
    private List<TripulanteEntity> tripulacion = new ArrayList<>();
}
