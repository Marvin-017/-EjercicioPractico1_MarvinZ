package caso1.service;

import java.util.List;
import caso1.domain.Categoria;

public interface CategoriaService {
    List<Categoria> listar();
    void guardar(Categoria c);
    void eliminar(int id);
    Categoria buscar(int id);
}