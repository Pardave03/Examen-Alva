package pe.edu.upeu.pruebita.controller.general;

import pe.edu.upeu.pruebita.dto.CDDTO;
import pe.edu.upeu.pruebita.service.service.CDService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/CDs")
@CrossOrigin(origins = "*")
public class CdController {

    private static final Logger logger = LoggerFactory.getLogger(CdController.class);

    private final CDService CDService;

    public CdController(CDService CDService) {
        this.CDService = CDService;
    }

    @GetMapping
    public ResponseEntity<List<CDDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los CDs");
            List<CDDTO> CDs = CDService.findAll();
            return ResponseEntity.ok(CDs);
        } catch (ServiceException e) {
            logger.error("Error al obtener CDs: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CDDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando CD con id: {}", id);
            CDDTO CDDTO = CDService.findById(id);
            return ResponseEntity.ok(CDDTO);
        } catch (ServiceException e) {
            logger.warn("CD no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CDDTO CDDTO) {
        try {
            logger.info("Creando nuevo CD");

            // Validaciones básicas: NRO_CD es el campo clave
            if (CDDTO.getNroCd() == null || CDDTO.getNroCd().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El número de CD (NRO_CD) es obligatorio");
            }

            CDDTO CDCreado = CDService.create(CDDTO);
            logger.info("CD creado exitosamente con id: {}", CDCreado.getIdCd());
            return new ResponseEntity<>(CDCreado, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear CD: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear CD: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CDDTO CDDTO) {
        try {
            logger.info("Actualizando CD con id: {}", id);

            if (CDDTO.getNroCd() != null && CDDTO.getNroCd().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El número de CD (NRO_CD) no puede estar vacío");
            }

            CDDTO CDActualizado = CDService.update(id, CDDTO);
            return ResponseEntity.ok(CDActualizado);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar CD con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando CD con id: {}", id);
            CDService.deleteById(id);
            logger.info("CD eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar CD con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}