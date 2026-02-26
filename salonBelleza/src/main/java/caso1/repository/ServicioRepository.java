package caso1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import caso1.domain.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {
}