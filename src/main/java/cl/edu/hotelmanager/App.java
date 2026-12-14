package cl.edu.hotelmanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("views/MainView.fxml"));
        Scene scene = new Scene(loader.load(), 1100, 670);
        scene.getStylesheets().add(App.class.getResource("styles/app.css").toExternalForm());
        stage.setTitle("HotelManager | Inscripciones de estadías");
        stage.setMinWidth(940); stage.setMinHeight(610);
        stage.setScene(scene); stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
