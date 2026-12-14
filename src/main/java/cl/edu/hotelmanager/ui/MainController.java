package cl.edu.hotelmanager.ui;

import cl.edu.hotelmanager.App;
import cl.edu.hotelmanager.dao.*;
import cl.edu.hotelmanager.model.Reserva;
import cl.edu.hotelmanager.repository.HotelRepository;
import javafx.beans.property.*;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.*;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.*;

public final class MainController {
    @FXML private TableView<Reserva> tabla;
    @FXML private TableColumn<Reserva,Number> colId,colNoches,colPiso,colTotal;
    @FXML private TableColumn<Reserva,String> colHuesped,colDocumento,colHabitacion,colEntrada,colSalida;
    @FXML private TextField filtro;
    @FXML private Label estado,contador;
    @FXML private Button editarBtn,eliminarBtn;
    private final HotelRepository repository=new HotelRepository(new JdbcHabitacionDAO(),new JdbcReservaDAO());
    private final ObservableList<Reserva> items=FXCollections.observableArrayList();
    private final FilteredList<Reserva> filtrados=new FilteredList<>(items,r->true);
    private static final NumberFormat MONEDA=NumberFormat.getCurrencyInstance(new Locale("es","CL"));

    @FXML private void initialize(){
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        colId.setCellValueFactory(c->new SimpleLongProperty(c.getValue().getId()));
        colHuesped.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getHuesped()));
        colDocumento.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getDocumento()));
        colHabitacion.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getHabitacion().getCodigo()+" · "+c.getValue().getHabitacion().getTipo()));
        colPiso.setCellValueFactory(c->new SimpleIntegerProperty(c.getValue().getHabitacion().getPiso().getNumero()));
        colEntrada.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getEntrada().toString()));
        colSalida.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getSalida().toString()));
        colNoches.setCellValueFactory(c->new SimpleLongProperty(c.getValue().getNoches()));
        colTotal.setCellValueFactory(c->new SimpleLongProperty(c.getValue().getTotal()));
        colTotal.setCellFactory(col->new TableCell<>(){
            @Override protected void updateItem(Number value,boolean empty){
                super.updateItem(value,empty);
                setText(empty||value==null?"":MONEDA.format(value.longValue()));
            }
        });
        tabla.setItems(filtrados);
        tabla.setPlaceholder(new Label("No hay inscripciones para mostrar."));
        filtro.textProperty().addListener((obs,antes,actual)->{
            String q=actual==null?"":actual.trim().toLowerCase(Locale.ROOT);
            filtrados.setPredicate(r->q.isEmpty()||r.getHuesped().toLowerCase(Locale.ROOT).contains(q)
                ||r.getDocumento().toLowerCase(Locale.ROOT).contains(q)
                ||r.getHabitacion().getCodigo().toLowerCase(Locale.ROOT).contains(q)
                ||String.valueOf(r.getHabitacion().getPiso().getNumero()).equals(q));
            actualizarContador();
        });
        editarBtn.disableProperty().bind(tabla.getSelectionModel().selectedItemProperty().isNull());
        eliminarBtn.disableProperty().bind(tabla.getSelectionModel().selectedItemProperty().isNull());
        cargar();
    }
    private void actualizarContador(){contador.setText(filtrados.size()+" inscripciones visibles");}
    private void mensaje(String s,boolean error){estado.setText(s);estado.getStyleClass().removeAll("error","success");estado.getStyleClass().add(error?"error":"success");}
    @FXML private void cargar(){
        try{items.setAll(repository.obtenerInscripciones());actualizarContador();mensaje("Datos sincronizados con MySQL.",false);}
        catch(PersistenciaException e){items.clear();actualizarContador();mensaje(e.getMessage(),true);}
    }
    @FXML private void nueva(){abrirFormulario(null);}
    @FXML private void editar(){Reserva r=tabla.getSelectionModel().getSelectedItem();if(r!=null)abrirFormulario(r);}
    private void abrirFormulario(Reserva original){
        try{
            FXMLLoader loader=new FXMLLoader(App.class.getResource("views/ReservaForm.fxml"));
            Parent root=loader.load();
            FormController controller=loader.getController();
            controller.preparar(original,repository);
            Stage popup=new Stage(); popup.initOwner(tabla.getScene().getWindow());popup.initModality(Modality.WINDOW_MODAL);
            popup.setTitle(original==null?"Nueva inscripción":"Editar inscripción #"+original.getId());
            Scene scene=new Scene(root,610,650);
            scene.getStylesheets().add(App.class.getResource("styles/app.css").toExternalForm());
            popup.setScene(scene);popup.setResizable(false);popup.showAndWait();
            if(controller.guardado()){
                cargar();mensaje(original==null?"Inscripción registrada correctamente.":"Inscripción actualizada correctamente.",false);
            }
        }catch(IOException e){mensaje("No se pudo abrir el formulario.",true);}
        catch(PersistenciaException e){mensaje(e.getMessage(),true);}
    }
    @FXML private void eliminar(){
        Reserva r=tabla.getSelectionModel().getSelectedItem();if(r==null)return;
        Alert confirmacion=new Alert(Alert.AlertType.CONFIRMATION,
            "¿Eliminar la inscripción de "+r.getHuesped()+"?",ButtonType.YES,ButtonType.NO);
        confirmacion.setHeaderText("Confirmar eliminación");
        confirmacion.initOwner(tabla.getScene().getWindow());
        if(confirmacion.showAndWait().orElse(ButtonType.NO)!=ButtonType.YES)return;
        try{repository.eliminar(r.getId());cargar();mensaje("Inscripción eliminada correctamente.",false);}
        catch(PersistenciaException e){mensaje(e.getMessage(),true);}
    }
}
