package caso1.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import caso1.domain.Categoria;
import caso1.repository.CategoriaRepository;
import caso1.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    @Override
    public void guardar(Categoria c) {
        categoriaRepository.save(c);
    }

    @Override
    public void eliminar(int id) {
        categoriaRepository.deleteById(id);
    }

    @Override
    public Categoria buscar(int id) {
        return categoriaRepository.findById(id).orElse(null);
    }
}