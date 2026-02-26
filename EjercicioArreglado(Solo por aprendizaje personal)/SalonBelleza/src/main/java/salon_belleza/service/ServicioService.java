package salon_belleza.service;

import salon_belleza.domain.Servicio;
import java.util.List;

public interface ServicioService {
    List<Servicio> listarTodos();
    Servicio guardar(Servicio servicio);
    Servicio buscarPorId(Integer id);
    void eliminar(Integer id);
}