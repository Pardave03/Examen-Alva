package pe.edu.upeu.pruebita.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.pruebita.dto.DetalleAlquilerDTO;
import pe.edu.upeu.pruebita.entity.DetalleAlquiler;
import pe.edu.upeu.pruebita.mapper.base.BaseMappers;

@Mapper(componentModel = "spring")
public interface DetalleAlquilerMapper extends BaseMappers<DetalleAlquiler, DetalleAlquilerDTO> {

    // DTO → Entity: Ignorar las relaciones 'alquiler' y 'cd' (FKs)
    @Mapping(target = "alquiler", ignore = true)
    @Mapping(target = "cd", ignore = true)
    DetalleAlquiler toEntity(DetalleAlquilerDTO detalleAlquilerDTO);

    // Entity → DTO: Incluir las relaciones 'alquiler' y 'cd'
    @Mapping(source = "alquiler", target = "alquiler")
    @Mapping(source = "cd", target = "cd")
    DetalleAlquilerDTO toDTO(DetalleAlquiler detalleAlquiler);
}