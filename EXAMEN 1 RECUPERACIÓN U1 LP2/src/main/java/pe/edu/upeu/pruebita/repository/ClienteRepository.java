package pe.edu.upeu.pruebita.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.pruebita.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {
}
