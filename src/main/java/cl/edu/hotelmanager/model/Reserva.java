package cl.edu.hotelmanager.model;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Inscripción de estadía (registro principal del CRUD). */
public final class Reserva {
    private final long id;
    private final String huesped;
    private final String documento;
    private final Habitacion habitacion;
    private final LocalDate entrada;
    private final LocalDate salida;
    public Reserva(long id,String huesped,String documento,Habitacion habitacion,LocalDate entrada,LocalDate salida){
        if(huesped==null || huesped.isBlank()) throw new IllegalArgumentException("Ingresa el nombre del huésped.");
        if(documento==null || documento.isBlank()) throw new IllegalArgumentException("Ingresa el documento del huésped.");
        if(habitacion==null) throw new IllegalArgumentException("Selecciona una habitación.");
        if(entrada==null || salida==null || !salida.isAfter(entrada))
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la entrada.");
        this.id=id;this.huesped=huesped.trim();this.documento=documento.trim();
        this.habitacion=habitacion;this.entrada=entrada;this.salida=salida;
    }
    public long getId(){return id;}
    public String getHuesped(){return huesped;}
    public String getDocumento(){return documento;}
    public Habitacion getHabitacion(){return habitacion;}
    public LocalDate getEntrada(){return entrada;}
    public LocalDate getSalida(){return salida;}
    public long getNoches(){return ChronoUnit.DAYS.between(entrada,salida);}
    public long getTotal(){return habitacion.calcularTotal(getNoches());}
    public Reserva conId(long nuevoId){return new Reserva(nuevoId,huesped,documento,habitacion,entrada,salida);}
}
