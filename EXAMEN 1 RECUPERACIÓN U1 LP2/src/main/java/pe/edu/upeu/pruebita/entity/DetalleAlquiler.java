package pe.edu.upeu.pruebita.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "DETALLE_ALQUILER")
public class DetalleAlquiler {

    // ID DETALLE (PK)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_DETALLE")
    private Long idDetalle;

    // ID ALQUILER (FK) - Relación Muchos a Uno
    @ManyToOne
    @JoinColumn(name = "ID_ALQUILER", nullable = false)
    private Alquiler alquiler; // Relación con la clase Alquiler

    // ID CD (FK) - Relación Muchos a Uno
    @ManyToOne
    @JoinColumn(name = "ID_CD", nullable = false)
    private CD cd; // Relación con la clase Cd

    // dias prestamo
    @Column(name = "DIAS_PRESTAMO", nullable = false)
    private Integer diasPrestamo;

    // fecha devolucion
    @Column(name = "FECHA_DEVOLUCION", nullable = true) // La fecha de devolución puede ser nula hasta que se devuelva
    private LocalDate fechaDevolucion;
}