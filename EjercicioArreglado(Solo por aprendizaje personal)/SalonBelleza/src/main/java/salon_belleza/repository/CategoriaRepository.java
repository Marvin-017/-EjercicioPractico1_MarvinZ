package salon_belleza.repository;

import salon_belleza.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    // Con solo extender JpaRepository, ya tenemos acceso a métodos como save(), findAll(), findById(), deleteById().
}