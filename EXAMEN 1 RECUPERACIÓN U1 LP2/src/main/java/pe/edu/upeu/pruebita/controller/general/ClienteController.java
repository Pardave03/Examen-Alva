package pe.edu.upeu.pruebita.controller.general;

import pe.edu.upeu.pruebita.dto.ClienteDTO;
import pe.edu.upeu.pruebita.service.service.ClienteService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    private static final Logger logger = LoggerFactory.getLogger(ClienteController.class);

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los clientes");
            List<ClienteDTO> clientes = clienteService.findAll();
            return ResponseEntity.ok(clientes);
        } catch (ServiceException e) {
            logger.error("Error al obtener clientes: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando cliente con id: {}", id);
            ClienteDTO clienteDTO = clienteService.findById(id);
            return ResponseEntity.ok(clienteDTO);
        } catch (ServiceException e) {
            logger.warn("Cliente no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ClienteDTO clienteDTO) {
        try {
            logger.info("Creando nuevo cliente");

            // Validaciones básicas: Nro DNI y Nombre son campos críticos
            if (clienteDTO.getNroDni() == null || clienteDTO.getNroDni().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El número de DNI es obligatorio");
            }
            if (clienteDTO.getNombreCliente() == null || clienteDTO.getNombreCliente().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El nombre del cliente es obligatorio");
            }

            ClienteDTO clienteCreado = clienteService.create(clienteDTO);
            logger.info("Cliente creado exitosamente con id: {}", clienteCreado.getIdCliente());
            return new ResponseEntity<>(clienteCreado, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear cliente: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear cliente: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) {
        try {
            logger.info("Actualizando cliente con id: {}", id);

            // Validaciones (opcional: podrían ser más estrictas que en el create,
            // pero mantenemos la consistencia con el ejemplo)
            if (clienteDTO.getNroDni() != null && clienteDTO.getNroDni().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El número de DNI no puede estar vacío");
            }

            ClienteDTO clienteActualizado = clienteService.update(id, clienteDTO);
            return ResponseEntity.ok(clienteActualizado);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar cliente con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando cliente con id: {}", id);
            clienteService.deleteById(id);
            logger.info("Cliente eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar cliente con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}