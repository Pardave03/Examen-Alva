package pe.edu.upeu.pruebita.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ClienteDTO {
    private Long idCliente;
    private String direccionCliente;
    private String telefono;
    private String nombreCliente;
    private String email;
    private String nroDni;
    private LocalDate fechaNacimiento;
    private LocalDate fechaInscripcion;
    private String temaInteres;
    private String estado;
}