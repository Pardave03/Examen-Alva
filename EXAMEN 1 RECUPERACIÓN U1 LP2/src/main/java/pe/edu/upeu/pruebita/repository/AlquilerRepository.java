package pe.edu.upeu.pruebita.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.pruebita.entity.Alquiler;

public interface AlquilerRepository extends JpaRepository<Alquiler, Long> {
}
