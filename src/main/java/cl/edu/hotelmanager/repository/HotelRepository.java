package cl.edu.hotelmanager.repository;
import cl.edu.hotelmanager.dao.*;
import cl.edu.hotelmanager.model.*;
import java.util.*;
/** Fachada central para la vista: el controlador no conoce JDBC ni SQL. */
public final class HotelRepository {
    private final HabitacionDAO habitaciones;
    private final ReservaDAO reservas;
    public HotelRepository(HabitacionDAO habitaciones, ReservaDAO reservas){
        this.habitaciones=Objects.requireNonNull(habitaciones);this.reservas=Objects.requireNonNull(reservas);
    }
    public List<Habitacion> obtenerHabitaciones(){return habitaciones.obtenerTodas();}
    public List<Reserva> obtenerInscripciones(){return reservas.obtenerTodas();}
    public Reserva registrar(Reserva r){return reservas.insertar(r);}
    public void actualizar(Reserva r){reservas.actualizar(r);}
    public void eliminar(long id){reservas.eliminar(id);}
}
