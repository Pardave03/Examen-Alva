package pe.edu.upeu.pruebita.service.impl;

import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import pe.edu.upeu.pruebita.dto.ClienteDTO;
import pe.edu.upeu.pruebita.entity.Cliente;
import pe.edu.upeu.pruebita.mapper.ClienteMapper;
import pe.edu.upeu.pruebita.repository.ClienteRepository;
import pe.edu.upeu.pruebita.service.service.ClienteService; // Asumiendo esta interfaz

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteServiceImpl(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    @Override
    public ClienteDTO create(ClienteDTO clienteDTO) throws ServiceException {
        try {
            Cliente cliente = clienteMapper.toEntity(clienteDTO);
            Cliente clienteSaved = clienteRepository.save(cliente);
            return clienteMapper.toDTO(clienteSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Cliente: " + e.getMessage());
        }
    }

    @Override
    public ClienteDTO update(Long id, ClienteDTO clienteDTO) throws ServiceException {
        try {
            Cliente clienteExistente = clienteRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe el cliente con id: " + id));

            // Actualizar campos básicos
            // NOTA: Se actualiza directamente desde el DTO, excepto el ID.
            Cliente clienteActualizado = clienteMapper.toEntity(clienteDTO);
            clienteActualizado.setIdCliente(id); // Asegura que el ID se mantiene

            Cliente clienteSaved = clienteRepository.save(clienteActualizado);
            return clienteMapper.toDTO(clienteSaved);

        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el cliente: " + e.getMessage());
        }
    }

    @Override
    public ClienteDTO findById(Long id) throws ServiceException {
        try {
            Cliente cliente = clienteRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe el cliente con id: " + id));
            return clienteMapper.toDTO(cliente);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el cliente con id " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!clienteRepository.existsById(id)) {
                throw new ServiceException("No existe el cliente con id: " + id);
            }
            clienteRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el cliente con id " + id, e);
        }
    }

    @Override
    public List<ClienteDTO> findAll() throws ServiceException {
        try {
            return clienteRepository.findAll().stream()
                    .map(clienteMapper::toDTO)
                    .toList(); // Usando .toList() de Java 16+
        } catch (Exception e) {
            throw new ServiceException("Error al listar los clientes: " + e.getMessage());
        }
    }
}