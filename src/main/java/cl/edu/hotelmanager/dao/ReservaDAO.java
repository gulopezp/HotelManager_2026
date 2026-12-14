package cl.edu.hotelmanager.dao;
import cl.edu.hotelmanager.model.Reserva;
import java.util.List;
public interface ReservaDAO {
    List<Reserva> obtenerTodas();
    Reserva insertar(Reserva reserva);
    void actualizar(Reserva reserva);
    void eliminar(long id);
}
