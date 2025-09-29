package pe.edu.upeu.pruebita.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.pruebita.dto.AlquilerDTO;
import pe.edu.upeu.pruebita.entity.Alquiler;
import pe.edu.upeu.pruebita.mapper.base.BaseMappers;

@Mapper(componentModel = "spring")
public interface AlquilerMapper extends BaseMappers<Alquiler, AlquilerDTO> {

    // DTO → Entity: Ignorar la relación 'cliente' (FK)
    @Mapping(target = "cliente", ignore = true)
    Alquiler toEntity(AlquilerDTO alquilerDTO);

    // Entity → DTO: Incluir la relación 'cliente'
    @Mapping(source = "cliente", target = "cliente")
    AlquilerDTO toDTO(Alquiler alquiler);
}