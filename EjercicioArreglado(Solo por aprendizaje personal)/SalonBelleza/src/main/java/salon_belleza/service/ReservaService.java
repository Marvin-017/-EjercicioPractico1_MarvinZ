package salon_belleza.service;

import salon_belleza.domain.Reserva;
import java.util.List;

public interface ReservaService {
    List<Reserva> listarTodas();
    Reserva guardar(Reserva reserva);
    Reserva buscarPorId(Integer id);
    void eliminar(Integer id);
}