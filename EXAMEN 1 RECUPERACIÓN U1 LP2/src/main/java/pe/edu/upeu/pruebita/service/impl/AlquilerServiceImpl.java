package pe.edu.upeu.pruebita.service.impl;

import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import pe.edu.upeu.pruebita.dto.AlquilerDTO;
import pe.edu.upeu.pruebita.entity.Alquiler;
import pe.edu.upeu.pruebita.entity.Cliente;
import pe.edu.upeu.pruebita.mapper.AlquilerMapper;
import pe.edu.upeu.pruebita.repository.AlquilerRepository;
import pe.edu.upeu.pruebita.repository.ClienteRepository;
import pe.edu.upeu.pruebita.service.service.AlquilerService; // Asumiendo esta interfaz

import java.util.List;
import java.util.Optional;

@Service
public class AlquilerServiceImpl implements AlquilerService {

    private final AlquilerRepository alquilerRepository;
    private final AlquilerMapper alquilerMapper;
    private final ClienteRepository clienteRepository;

    public AlquilerServiceImpl(AlquilerRepository alquilerRepository,
                               AlquilerMapper alquilerMapper,
                               ClienteRepository clienteRepository) {
        this.alquilerRepository = alquilerRepository;
        this.alquilerMapper = alquilerMapper;
        this.clienteRepository = clienteRepository;
    }

    // --- Lógica para buscar y asignar el Cliente (FK) ---
    private void assignCliente(Alquiler alquiler, AlquilerDTO alquilerDTO) throws ServiceException {
        if (alquilerDTO.getCliente() != null && alquilerDTO.getCliente().getIdCliente() != null) {
            Long clienteId = alquilerDTO.getCliente().getIdCliente();
            Cliente cliente = clienteRepository.findById(clienteId)
                    .orElseThrow(() -> new ServiceException("No existe el cliente con id: " + clienteId));
            alquiler.setCliente(cliente);
        } else {
            // Opcional: Manejar si el cliente es obligatorio y no se proporciona
            throw new ServiceException("El cliente es obligatorio para el alquiler.");
        }
    }

    @Override
    public AlquilerDTO create(AlquilerDTO alquilerDTO) throws ServiceException {
        try {
            Alquiler alquiler = alquilerMapper.toEntity(alquilerDTO);
            assignCliente(alquiler, alquilerDTO); // Asignar la entidad Cliente

            Alquiler alquilerSaved = alquilerRepository.save(alquiler);
            return alquilerMapper.toDTO(alquilerSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Alquiler: " + e.getMessage());
        }
    }

    @Override
    public AlquilerDTO update(Long id, AlquilerDTO alquilerDTO) throws ServiceException {
        try {
            Alquiler alquilerExistente = alquilerRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe el alquiler con id: " + id));

            // Actualizar campos básicos
            alquilerExistente.setFechaAlquiler(alquilerDTO.getFechaAlquiler());
            alquilerExistente.setValorAlquiler(alquilerDTO.getValorAlquiler());

            // Actualizar FK: buscar y asignar el Cliente
            assignCliente(alquilerExistente, alquilerDTO);

            Alquiler alquilerActualizado = alquilerRepository.save(alquilerExistente);
            return alquilerMapper.toDTO(alquilerActualizado);

        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el alquiler: " + e.getMessage());
        }
    }

    @Override
    public AlquilerDTO findById(Long id) throws ServiceException {
        try {
            Alquiler alquiler = alquilerRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe el alquiler con id: " + id));
            return alquilerMapper.toDTO(alquiler);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el alquiler con id " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!alquilerRepository.existsById(id)) {
                throw new ServiceException("No existe el alquiler con id: " + id);
            }
            alquilerRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el alquiler con id " + id, e);
        }
    }

    @Override
    public List<AlquilerDTO> findAll() throws ServiceException {
        try {
            return alquilerRepository.findAll().stream()
                    .map(alquilerMapper::toDTO)
                    .toList();
        } catch (Exception e) {
            throw new ServiceException("Error al listar los alquileres: " + e.getMessage());
        }
    }
}