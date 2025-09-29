package pe.edu.upeu.pruebita.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pe.edu.upeu.pruebita.entity.Cliente; // Importamos la Entidad Cliente

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AlquilerDTO {
    private Long idAlquiler;
    private Cliente cliente; // Entidad directa (FK)
    private LocalDate fechaAlquiler;
    private BigDecimal valorAlquiler;

    // NOTA: No incluimos la lista de DetalleAlquileres aquí,
    // ya que generalmente los DTOs están diseñados para transferir datos de forma plana.
}