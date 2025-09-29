package pe.edu.upeu.pruebita.mapper;

import org.mapstruct.Mapper;
import pe.edu.upeu.pruebita.dto.CDDTO;
import pe.edu.upeu.pruebita.entity.CD;
import pe.edu.upeu.pruebita.mapper.base.BaseMappers;

@Mapper(componentModel = "spring")
public interface CDMapper extends BaseMappers<CD, CDDTO> {

    // Conversión DTO -> Entity (directo)
    CD toEntity(CDDTO cdDTO);

    // Conversión Entity -> DTO (directo)
    CDDTO toDTO(CD cd);
}