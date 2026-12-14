package cl.edu.hotelmanager.ui;
import cl.edu.hotelmanager.dao.PersistenciaException;
import cl.edu.hotelmanager.model.*;
import cl.edu.hotelmanager.repository.HotelRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.text.NumberFormat;
import java.util.*;

public final class FormController {
    @FXML private TextField nombre,documento;
    @FXML private ComboBox<Habitacion> habitacion;
    @FXML private DatePicker entrada,salida;
    @FXML private Label detalle,precio,error;
    private HotelRepository repository;
    private Reserva original;
    private boolean guardado;
    private static final NumberFormat MONEDA=NumberFormat.getCurrencyInstance(new Locale("es","CL"));

    public void preparar(Reserva original,HotelRepository repository){
        this.repository=repository;this.original=original;
        List<Habitacion> opciones=repository.obtenerHabitaciones();
        habitacion.setItems(FXCollections.observableArrayList(opciones));
        habitacion.setCellFactory(combo->new ListCell<>(){
            @Override protected void updateItem(Habitacion h,boolean empty){super.updateItem(h,empty);setText(empty||h==null?null:etiqueta(h));}
        });
        habitacion.setButtonCell(new ListCell<>(){
            @Override protected void updateItem(Habitacion h,boolean empty){super.updateItem(h,empty);setText(empty||h==null?null:etiqueta(h));}
        });
        habitacion.valueProperty().addListener((o,v,n)->calcular());
        entrada.valueProperty().addListener((o,v,n)->calcular());
        salida.valueProperty().addListener((o,v,n)->calcular());
        if(original!=null){
            nombre.setText(original.getHuesped());documento.setText(original.getDocumento());
            opciones.stream().filter(h->h.getId()==original.getHabitacion().getId()).findFirst().ifPresent(habitacion::setValue);
            entrada.setValue(original.getEntrada());salida.setValue(original.getSalida());
        }else{
            entrada.setValue(LocalDate.now());salida.setValue(LocalDate.now().plusDays(1));
        }
        calcular();
    }
    private String etiqueta(Habitacion h){return h.getCodigo()+" · "+h.getTipo()+" · Piso "+h.getPiso().getNumero();}
    private void calcular(){
        Habitacion h=habitacion.getValue();
        detalle.setText(h==null?"Selecciona una habitación para ver sus atributos.":h.getCaracteristica()+" | Capacidad: "+h.getCapacidad());
        if(h!=null&&entrada.getValue()!=null&&salida.getValue()!=null&&salida.getValue().isAfter(entrada.getValue())){
            long noches=ChronoUnit.DAYS.between(entrada.getValue(),salida.getValue());
            precio.setText(noches+" noche(s) · "+MONEDA.format(h.calcularTotal(noches)));
        }else precio.setText("Selecciona fechas válidas para calcular el total.");
    }
    @FXML private void guardar(){
        try{
            Reserva r=new Reserva(original==null?0:original.getId(),nombre.getText(),documento.getText(),
                habitacion.getValue(),entrada.getValue(),salida.getValue());
            if(original==null) repository.registrar(r);else repository.actualizar(r);
            guardado=true;cerrar();
        }catch(IllegalArgumentException|PersistenciaException ex){error.setText(ex.getMessage());}
    }
    @FXML private void cancelar(){cerrar();}
    private void cerrar(){((Stage)nombre.getScene().getWindow()).close();}
    public boolean guardado(){return guardado;}
}
