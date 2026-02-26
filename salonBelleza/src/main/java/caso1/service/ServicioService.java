package caso1.service;

import java.util.List;
import caso1.domain.Servicio;

public interface ServicioService {
    List<Servicio> listar();
    void guardar(Servicio s);
    void eliminar(int id);
    Servicio buscar(int id);
}