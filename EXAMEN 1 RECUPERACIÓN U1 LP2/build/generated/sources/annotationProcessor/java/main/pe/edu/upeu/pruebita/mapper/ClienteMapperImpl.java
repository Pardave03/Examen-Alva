package pe.edu.upeu.pruebita.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.pruebita.dto.ClienteDTO;
import pe.edu.upeu.pruebita.entity.Cliente;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-29T16:39:35-0500",
    comments = "version: 1.6.0, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.3.jar, environment: Java 21.0.7 (Oracle Corporation)"
)
@Component
public class ClienteMapperImpl implements ClienteMapper {

    @Override
    public List<ClienteDTO> toDTOs(List<Cliente> list) {
        if ( list == null ) {
            return null;
        }

        List<ClienteDTO> list1 = new ArrayList<ClienteDTO>( list.size() );
        for ( Cliente cliente : list ) {
            list1.add( toDTO( cliente ) );
        }

        return list1;
    }

    @Override
    public List<Cliente> toEntityList(List<ClienteDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Cliente> list1 = new ArrayList<Cliente>( list.size() );
        for ( ClienteDTO clienteDTO : list ) {
            list1.add( toEntity( clienteDTO ) );
        }

        return list1;
    }

    @Override
    public Cliente toEntity(ClienteDTO clienteDTO) {
        if ( clienteDTO == null ) {
            return null;
        }

        Cliente.ClienteBuilder cliente = Cliente.builder();

        cliente.idCliente( clienteDTO.getIdCliente() );
        cliente.direccionCliente( clienteDTO.getDireccionCliente() );
        cliente.telefono( clienteDTO.getTelefono() );
        cliente.nombreCliente( clienteDTO.getNombreCliente() );
        cliente.email( clienteDTO.getEmail() );
        cliente.nroDni( clienteDTO.getNroDni() );
        cliente.fechaNacimiento( clienteDTO.getFechaNacimiento() );
        cliente.fechaInscripcion( clienteDTO.getFechaInscripcion() );
        cliente.temaInteres( clienteDTO.getTemaInteres() );
        cliente.estado( clienteDTO.getEstado() );

        return cliente.build();
    }

    @Override
    public ClienteDTO toDTO(Cliente cliente) {
        if ( cliente == null ) {
            return null;
        }

        ClienteDTO clienteDTO = new ClienteDTO();

        clienteDTO.setIdCliente( cliente.getIdCliente() );
        clienteDTO.setDireccionCliente( cliente.getDireccionCliente() );
        clienteDTO.setTelefono( cliente.getTelefono() );
        clienteDTO.setNombreCliente( cliente.getNombreCliente() );
        clienteDTO.setEmail( cliente.getEmail() );
        clienteDTO.setNroDni( cliente.getNroDni() );
        clienteDTO.setFechaNacimiento( cliente.getFechaNacimiento() );
        clienteDTO.setFechaInscripcion( cliente.getFechaInscripcion() );
        clienteDTO.setTemaInteres( cliente.getTemaInteres() );
        clienteDTO.setEstado( cliente.getEstado() );

        return clienteDTO;
    }
}
