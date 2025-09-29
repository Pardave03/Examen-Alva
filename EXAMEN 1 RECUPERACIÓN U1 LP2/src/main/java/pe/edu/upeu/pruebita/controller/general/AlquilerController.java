package pe.edu.upeu.pruebita.controller.general;

import pe.edu.upeu.pruebita.dto.AlquilerDTO;
import pe.edu.upeu.pruebita.service.service.AlquilerService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/alquileres")
@CrossOrigin(origins = "*")
public class AlquilerController {

    private static final Logger logger = LoggerFactory.getLogger(AlquilerController.class);

    private final AlquilerService alquilerService;

    public AlquilerController(AlquilerService alquilerService) {
        this.alquilerService = alquilerService;
    }

    @GetMapping
    public ResponseEntity<List<AlquilerDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los alquileres");
            List<AlquilerDTO> alquileres = alquilerService.findAll();
            return ResponseEntity.ok(alquileres);
        } catch (ServiceException e) {
            logger.error("Error al obtener alquileres: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlquilerDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando alquiler con id: {}", id);
            AlquilerDTO alquilerDTO = alquilerService.findById(id);
            return ResponseEntity.ok(alquilerDTO);
        } catch (ServiceException e) {
            logger.warn("Alquiler no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody AlquilerDTO alquilerDTO) {
        try {
            logger.info("Creando nuevo alquiler");

            // Validaciones básicas
            if (alquilerDTO.getCliente() == null || alquilerDTO.getCliente().getIdCliente() == null) {
                return ResponseEntity.badRequest().body("El ID del cliente es requerido para el alquiler");
            }
            if (alquilerDTO.getFechaAlquiler() == null) {
                return ResponseEntity.badRequest().body("La fecha de alquiler es requerida");
            }
            if (alquilerDTO.getValorAlquiler() == null || alquilerDTO.getValorAlquiler().compareTo(BigDecimal.ZERO) < 0) {
                return ResponseEntity.badRequest().body("El valor del alquiler debe ser mayor o igual a 0");
            }

            AlquilerDTO alquilerCreado = alquilerService.create(alquilerDTO);
            logger.info("Alquiler creado exitosamente con id: {}", alquilerCreado.getIdAlquiler());
            return new ResponseEntity<>(alquilerCreado, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear alquiler: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear alquiler: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody AlquilerDTO alquilerDTO) {
        try {
            logger.info("Actualizando alquiler con id: {}", id);

            if (alquilerDTO.getValorAlquiler() != null && alquilerDTO.getValorAlquiler().compareTo(BigDecimal.ZERO) < 0) {
                return ResponseEntity.badRequest().body("El valor del alquiler debe ser mayor o igual a 0");
            }
            // Otras validaciones de FK (cliente) se manejan en el Service

            AlquilerDTO alquilerActualizado = alquilerService.update(id, alquilerDTO);
            return ResponseEntity.ok(alquilerActualizado);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar alquiler con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando alquiler con id: {}", id);
            alquilerService.deleteById(id);
            logger.info("Alquiler eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar alquiler con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}