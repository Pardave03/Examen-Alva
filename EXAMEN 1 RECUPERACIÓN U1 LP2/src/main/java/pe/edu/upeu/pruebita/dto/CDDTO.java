package pe.edu.upeu.pruebita.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CDDTO {
    private Long idCd;
    private String nroCd;
    private String condicion;
    private String ubicacion;
    private String estado;
    // La referencia a Titulo ha sido eliminada.
}