package pe.edu.upeu.pruebita.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pe.edu.upeu.pruebita.entity.Alquiler; // Importamos la Entidad Alquiler
import pe.edu.upeu.pruebita.entity.CD;      // Importamos la Entidad Cd

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DetalleAlquilerDTO {
    private Long idDetalle;
    private Alquiler alquiler;      // Entidad directa (FK)
    private CD cd;                  // Entidad directa (FK)
    private Integer diasPrestamo;
    private LocalDate fechaDevolucion;
}