package pe.edu.upeu.pruebita.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.pruebita.dto.CDDTO;
import pe.edu.upeu.pruebita.entity.CD;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-29T16:39:36-0500",
    comments = "version: 1.6.0, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.3.jar, environment: Java 21.0.7 (Oracle Corporation)"
)
@Component
public class CDMapperImpl implements CDMapper {

    @Override
    public List<CDDTO> toDTOs(List<CD> list) {
        if ( list == null ) {
            return null;
        }

        List<CDDTO> list1 = new ArrayList<CDDTO>( list.size() );
        for ( CD cD : list ) {
            list1.add( toDTO( cD ) );
        }

        return list1;
    }

    @Override
    public List<CD> toEntityList(List<CDDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<CD> list1 = new ArrayList<CD>( list.size() );
        for ( CDDTO cDDTO : list ) {
            list1.add( toEntity( cDDTO ) );
        }

        return list1;
    }

    @Override
    public CD toEntity(CDDTO cdDTO) {
        if ( cdDTO == null ) {
            return null;
        }

        CD.CDBuilder cD = CD.builder();

        cD.idCd( cdDTO.getIdCd() );
        cD.nroCd( cdDTO.getNroCd() );
        cD.condicion( cdDTO.getCondicion() );
        cD.ubicacion( cdDTO.getUbicacion() );
        cD.estado( cdDTO.getEstado() );

        return cD.build();
    }

    @Override
    public CDDTO toDTO(CD cd) {
        if ( cd == null ) {
            return null;
        }

        CDDTO cDDTO = new CDDTO();

        cDDTO.setIdCd( cd.getIdCd() );
        cDDTO.setNroCd( cd.getNroCd() );
        cDDTO.setCondicion( cd.getCondicion() );
        cDDTO.setUbicacion( cd.getUbicacion() );
        cDDTO.setEstado( cd.getEstado() );

        return cDDTO;
    }
}
