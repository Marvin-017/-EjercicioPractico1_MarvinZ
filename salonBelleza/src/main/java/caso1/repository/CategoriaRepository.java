package caso1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import caso1.domain.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}