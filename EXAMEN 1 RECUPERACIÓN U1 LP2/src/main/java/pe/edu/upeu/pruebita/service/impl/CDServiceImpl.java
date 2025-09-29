package pe.edu.upeu.pruebita.service.impl;

import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import pe.edu.upeu.pruebita.dto.CDDTO;
import pe.edu.upeu.pruebita.entity.CD;
import pe.edu.upeu.pruebita.mapper.CDMapper;
import pe.edu.upeu.pruebita.repository.CDRepository;
import pe.edu.upeu.pruebita.service.service.CDService; // Asumiendo esta interfaz

import java.util.List;

@Service
public class CDServiceImpl implements CDService {

    private final CDRepository CDRepository;
    private final CDMapper CDMapper;

    public CDServiceImpl(CDRepository CDRepository, CDMapper CDMapper) {
        this.CDRepository = CDRepository;
        this.CDMapper = CDMapper;
    }

    @Override
    public CDDTO create(CDDTO CDDTO) throws ServiceException {
        try {
            CD CD = CDMapper.toEntity(CDDTO);
            CD CDSaved = CDRepository.save(CD);
            return CDMapper.toDTO(CDSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear CD: " + e.getMessage());
        }
    }

    @Override
    public CDDTO update(Long id, CDDTO CDDTO) throws ServiceException {
        try {
            if (!CDRepository.existsById(id)) {
                throw new ServiceException("No existe el CD con id: " + id);
            }

            CD CDActualizado = CDMapper.toEntity(CDDTO);
            CDActualizado.setIdCd(id); // Asegura que el ID se mantiene

            CD CDSaved = CDRepository.save(CDActualizado);
            return CDMapper.toDTO(CDSaved);

        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el CD: " + e.getMessage());
        }
    }

    @Override
    public CDDTO findById(Long id) throws ServiceException {
        try {
            CD CD = CDRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe el CD con id: " + id));
            return CDMapper.toDTO(CD);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el CD con id " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!CDRepository.existsById(id)) {
                throw new ServiceException("No existe el CD con id: " + id);
            }
            CDRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el CD con id " + id, e);
        }
    }

    @Override
    public List<CDDTO> findAll() throws ServiceException {
        try {
            return CDRepository.findAll().stream()
                    .map(CDMapper::toDTO)
                    .toList();
        } catch (Exception e) {
            throw new ServiceException("Error al listar los CDs: " + e.getMessage());
        }
    }
}