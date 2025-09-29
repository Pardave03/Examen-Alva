package pe.edu.upeu.pruebita.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.pruebita.dto.DetalleAlquilerDTO;
import pe.edu.upeu.pruebita.entity.DetalleAlquiler;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-29T16:39:36-0500",
    comments = "version: 1.6.0, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.3.jar, environment: Java 21.0.7 (Oracle Corporation)"
)
@Component
public class DetalleAlquilerMapperImpl implements DetalleAlquilerMapper {

    @Override
    public List<DetalleAlquilerDTO> toDTOs(List<DetalleAlquiler> list) {
        if ( list == null ) {
            return null;
        }

        List<DetalleAlquilerDTO> list1 = new ArrayList<DetalleAlquilerDTO>( list.size() );
        for ( DetalleAlquiler detalleAlquiler : list ) {
            list1.add( toDTO( detalleAlquiler ) );
        }

        return list1;
    }

    @Override
    public List<DetalleAlquiler> toEntityList(List<DetalleAlquilerDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<DetalleAlquiler> list1 = new ArrayList<DetalleAlquiler>( list.size() );
        for ( DetalleAlquilerDTO detalleAlquilerDTO : list ) {
            list1.add( toEntity( detalleAlquilerDTO ) );
        }

        return list1;
    }

    @Override
    public DetalleAlquiler toEntity(DetalleAlquilerDTO detalleAlquilerDTO) {
        if ( detalleAlquilerDTO == null ) {
            return null;
        }

        DetalleAlquiler.DetalleAlquilerBuilder detalleAlquiler = DetalleAlquiler.builder();

        detalleAlquiler.idDetalle( detalleAlquilerDTO.getIdDetalle() );
        detalleAlquiler.diasPrestamo( detalleAlquilerDTO.getDiasPrestamo() );
        detalleAlquiler.fechaDevolucion( detalleAlquilerDTO.getFechaDevolucion() );

        return detalleAlquiler.build();
    }

    @Override
    public DetalleAlquilerDTO toDTO(DetalleAlquiler detalleAlquiler) {
        if ( detalleAlquiler == null ) {
            return null;
        }

        DetalleAlquilerDTO detalleAlquilerDTO = new DetalleAlquilerDTO();

        detalleAlquilerDTO.setAlquiler( detalleAlquiler.getAlquiler() );
        detalleAlquilerDTO.setCd( detalleAlquiler.getCd() );
        detalleAlquilerDTO.setIdDetalle( detalleAlquiler.getIdDetalle() );
        detalleAlquilerDTO.setDiasPrestamo( detalleAlquiler.getDiasPrestamo() );
        detalleAlquilerDTO.setFechaDevolucion( detalleAlquiler.getFechaDevolucion() );

        return detalleAlquilerDTO;
    }
}
