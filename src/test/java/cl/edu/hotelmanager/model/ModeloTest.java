package cl.edu.hotelmanager.model;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
class ModeloTest {
    private final Piso piso=new Piso(1,1);
    @Test void tarifaPolimorfica(){
        Habitacion e=new Estandar(1,"E1",101,piso,2,true);
        Habitacion s=new Superior(2,"S1",102,piso,3,true);
        Habitacion suite=new Suite(3,"L1",103,piso,4,true);
        assertEquals(49500,e.calcularTarifaNoche());assertEquals(86250,s.calcularTarifaNoche());
        assertEquals(180000,suite.calcularTarifaNoche());
        assertEquals(99000,e.calcularTotal(2));assertEquals(89100,e.calcularTotal(2,10));
    }
    @Test void validacionesReserva(){
        Habitacion h=new Estandar(1,"E1",101,piso,2,false);
        assertThrows(IllegalArgumentException.class,()->new Reserva(0,"","123",h,LocalDate.now(),LocalDate.now().plusDays(1)));
        assertThrows(IllegalArgumentException.class,()->new Reserva(0,"Camila","123",h,LocalDate.now(),LocalDate.now()));
    }
    @Test void colaboracionEntreObjetos(){
        Habitacion h=new Suite(3,"L1",501,new Piso(3,5),4,false);
        Reserva r=new Reserva(0,"Camila","12.345.678-9",h,LocalDate.of(2027,1,5),LocalDate.of(2027,1,8));
        assertEquals(3,r.getNoches());assertEquals(450000,r.getTotal());assertEquals(5,r.getHabitacion().getPiso().getNumero());
    }
}
