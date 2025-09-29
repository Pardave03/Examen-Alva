package pe.edu.upeu.pruebita.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.pruebita.dto.AlquilerDTO;
import pe.edu.upeu.pruebita.entity.Alquiler;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-29T16:39:36-0500",
    comments = "version: 1.6.0, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.3.jar, environment: Java 21.0.7 (Oracle Corporation)"
)
@Component
public class AlquilerMapperImpl implements AlquilerMapper {

    @Override
    public List<AlquilerDTO> toDTOs(List<Alquiler> list) {
        if ( list == null ) {
            return null;
        }

        List<AlquilerDTO> list1 = new ArrayList<AlquilerDTO>( list.size() );
        for ( Alquiler alquiler : list ) {
            list1.add( toDTO( alquiler ) );
        }

        return list1;
    }

    @Override
    public List<Alquiler> toEntityList(List<AlquilerDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Alquiler> list1 = new ArrayList<Alquiler>( list.size() );
        for ( AlquilerDTO alquilerDTO : list ) {
            list1.add( toEntity( alquilerDTO ) );
        }

        return list1;
    }

    @Override
    public Alquiler toEntity(AlquilerDTO alquilerDTO) {
        if ( alquilerDTO == null ) {
            return null;
        }

        Alquiler.AlquilerBuilder alquiler = Alquiler.builder();

        alquiler.idAlquiler( alquilerDTO.getIdAlquiler() );
        alquiler.fechaAlquiler( alquilerDTO.getFechaAlquiler() );
        alquiler.valorAlquiler( alquilerDTO.getValorAlquiler() );

        return alquiler.build();
    }

    @Override
    public AlquilerDTO toDTO(Alquiler alquiler) {
        if ( alquiler == null ) {
            return null;
        }

        AlquilerDTO alquilerDTO = new AlquilerDTO();

        alquilerDTO.setCliente( alquiler.getCliente() );
        alquilerDTO.setIdAlquiler( alquiler.getIdAlquiler() );
        alquilerDTO.setFechaAlquiler( alquiler.getFechaAlquiler() );
        alquilerDTO.setValorAlquiler( alquiler.getValorAlquiler() );

        return alquilerDTO;
    }
}
