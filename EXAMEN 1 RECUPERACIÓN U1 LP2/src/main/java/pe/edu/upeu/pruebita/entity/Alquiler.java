package pe.edu.upeu.pruebita.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "ALQUILER")
public class Alquiler {

    // ID_ALQUILER (PK)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ALQUILER")
    private Long idAlquiler;

    // ID_CLIENTE (FK) - Relación Muchos a Uno
    @ManyToOne
    @JoinColumn(name = "ID_CLIENTE", nullable = false)
    private Cliente cliente; // Asumiendo que ya creaste la clase Cliente

    // fecha alquiler
    @Column(name = "FECHA_ALQUILER", nullable = false)
    private LocalDate fechaAlquiler;

    // valor alquiler
    @Column(name = "VALOR_ALQUILER", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorAlquiler;
}