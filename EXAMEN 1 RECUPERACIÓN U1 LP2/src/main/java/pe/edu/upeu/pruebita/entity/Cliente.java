package pe.edu.upeu.pruebita.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate; // Para manejar fechas

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "CLIENTE") // Nombre de la tabla
public class Cliente {

    // ID_CLIENTE (PK)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CLIENTE")
    private Long idCliente;

    // direccion cliente
    @Column(name = "DIRECCION_CLIENTE", nullable = true) // El '*' en la imagen sugiere que algunos campos podrían ser obligatorios, pero por convención, los campos que no son la PK o no tienen una restricción explícita de NOT NULL a veces se mapean como 'nullable = true'
    private String direccionCliente;

    // telefono
    @Column(name = "TELEFONO", nullable = true)
    private String telefono;

    // nombre cliente
    @Column(name = "NOMBRE_CLIENTE", nullable = true)
    private String nombreCliente;

    // email
    @Column(name = "EMAIL", nullable = true)
    private String email;

    // nro DNI
    @Column(name = "NRO_DNI", unique = true, nullable = true) // El DNI debería ser único
    private String nroDni;

    // fecha nacimiento
    @Column(name = "FECHA_NACIMIENTO", nullable = true)
    private LocalDate fechaNacimiento;

    // fecha inscripcion
    @Column(name = "FECHA_INSCRIPCION", nullable = true)
    private LocalDate fechaInscripcion;

    // tema interes
    @Column(name = "TEMA_INTERES", nullable = true)
    private String temaInteres;

    // estado
    @Column(name = "ESTADO", nullable = true)
    private String estado;
    // Opcional: Podrías usar un Boolean o un Enum si el estado es solo activo/inactivo.
    // private Boolean estado;
}