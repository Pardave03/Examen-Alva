package pe.edu.upeu.pruebita.mapper;

import org.mapstruct.Mapper;
import pe.edu.upeu.pruebita.dto.ClienteDTO;
import pe.edu.upeu.pruebita.entity.Cliente;
import pe.edu.upeu.pruebita.mapper.base.BaseMappers;

@Mapper(componentModel = "spring")
public interface ClienteMapper extends BaseMappers<Cliente, ClienteDTO> {

    // Conversión DTO -> Entity (directo)
    Cliente toEntity(ClienteDTO clienteDTO);

    // Conversión Entity -> DTO (directo)
    ClienteDTO toDTO(Cliente cliente);
}