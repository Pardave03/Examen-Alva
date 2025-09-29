package pe.edu.upeu.pruebita.service.impl;

import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import pe.edu.upeu.pruebita.dto.DetalleAlquilerDTO;
import pe.edu.upeu.pruebita.entity.Alquiler;
import pe.edu.upeu.pruebita.entity.CD;
import pe.edu.upeu.pruebita.entity.DetalleAlquiler;
import pe.edu.upeu.pruebita.mapper.DetalleAlquilerMapper;
import pe.edu.upeu.pruebita.repository.AlquilerRepository;
import pe.edu.upeu.pruebita.repository.CDRepository;
import pe.edu.upeu.pruebita.repository.DetalleAlquilerRepository;
import pe.edu.upeu.pruebita.service.service.DetalleAlquilerService; // Asumiendo esta interfaz

import java.util.List;

@Service
public class DetalleAlquilerServiceImpl implements DetalleAlquilerService {

    private final DetalleAlquilerRepository detalleAlquilerRepository;
    private final DetalleAlquilerMapper detalleAlquilerMapper;
    private final AlquilerRepository alquilerRepository;
    private final CDRepository CDRepository;

    public DetalleAlquilerServiceImpl(DetalleAlquilerRepository detalleAlquilerRepository,
                                      DetalleAlquilerMapper detalleAlquilerMapper,
                                      AlquilerRepository alquilerRepository,
                                      CDRepository CDRepository) {
        this.detalleAlquilerRepository = detalleAlquilerRepository;
        this.detalleAlquilerMapper = detalleAlquilerMapper;
        this.alquilerRepository = alquilerRepository;
        this.CDRepository = CDRepository;
    }

    // --- Lógica para buscar y asignar el Alquiler y el CD (FKs) ---
    private void assignRelations(DetalleAlquiler detalleAlquiler, DetalleAlquilerDTO detalleAlquilerDTO) throws ServiceException {
        // 1. Asignar Alquiler (FK)
        if (detalleAlquilerDTO.getAlquiler() != null && detalleAlquilerDTO.getAlquiler().getIdAlquiler() != null) {
            Long alquilerId = detalleAlquilerDTO.getAlquiler().getIdAlquiler();
            Alquiler alquiler = alquilerRepository.findById(alquilerId)
                    .orElseThrow(() -> new ServiceException("No existe el alquiler con id: " + alquilerId));
            detalleAlquiler.setAlquiler(alquiler);
        } else {
            throw new ServiceException("El Alquiler es obligatorio para el detalle.");
        }

        // 2. Asignar CD (FK)
        if (detalleAlquilerDTO.getCd() != null && detalleAlquilerDTO.getCd().getIdCd() != null) {
            Long CDId = detalleAlquilerDTO.getCd().getIdCd();
            CD CD = CDRepository.findById(CDId)
                    .orElseThrow(() -> new ServiceException("No existe el CD con id: " + CDId));
            detalleAlquiler.setCd(CD);
        } else {
            throw new ServiceException("El CD es obligatorio para el detalle.");
        }
    }

    @Override
    public DetalleAlquilerDTO create(DetalleAlquilerDTO detalleAlquilerDTO) throws ServiceException {
        try {
            DetalleAlquiler detalleAlquiler = detalleAlquilerMapper.toEntity(detalleAlquilerDTO);
            assignRelations(detalleAlquiler, detalleAlquilerDTO); // Asignar entidades completas

            DetalleAlquiler detalleSaved = detalleAlquilerRepository.save(detalleAlquiler);
            return detalleAlquilerMapper.toDTO(detalleSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear DetalleAlquiler: " + e.getMessage());
        }
    }

    @Override
    public DetalleAlquilerDTO update(Long id, DetalleAlquilerDTO detalleAlquilerDTO) throws ServiceException {
        try {
            DetalleAlquiler detalleExistente = detalleAlquilerRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe el detalle con id: " + id));

            // Actualizar campos básicos
            detalleExistente.setDiasPrestamo(detalleAlquilerDTO.getDiasPrestamo());
            detalleExistente.setFechaDevolucion(detalleAlquilerDTO.getFechaDevolucion());

            // Actualizar FKs: buscar y asignar las entidades completas
            assignRelations(detalleExistente, detalleAlquilerDTO);

            DetalleAlquiler detalleActualizado = detalleAlquilerRepository.save(detalleExistente);
            return detalleAlquilerMapper.toDTO(detalleActualizado);

        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el detalle: " + e.getMessage());
        }
    }

    @Override
    public DetalleAlquilerDTO findById(Long id) throws ServiceException {
        try {
            DetalleAlquiler detalleAlquiler = detalleAlquilerRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe el detalle con id: " + id));
            return detalleAlquilerMapper.toDTO(detalleAlquiler);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el detalle con id " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!detalleAlquilerRepository.existsById(id)) {
                throw new ServiceException("No existe el detalle con id: " + id);
            }
            detalleAlquilerRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el detalle con id " + id, e);
        }
    }

    @Override
    public List<DetalleAlquilerDTO> findAll() throws ServiceException {
        try {
            return detalleAlquilerRepository.findAll().stream()
                    .map(detalleAlquilerMapper::toDTO)
                    .toList();
        } catch (Exception e) {
            throw new ServiceException("Error al listar los detalles: " + e.getMessage());
        }
    }
}