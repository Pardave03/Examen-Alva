package pe.edu.upeu.pruebita.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "CD")
public class CD {

    // ID_CD (PK)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CD")
    private Long idCd;

    // nro CD
    @Column(name = "NRO_CD", unique = true, nullable = false) // Assuming nro CD should be unique and required
    private String nroCd;

    // condicion
    @Column(name = "CONDICION", nullable = true)
    private String condicion;

    // ubicacion
    @Column(name = "UBICACION", nullable = true)
    private String ubicacion;

    // estado
    @Column(name = "ESTADO", nullable = true)
    private String estado;


}