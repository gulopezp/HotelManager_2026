module cl.edu.hotelmanager {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    exports cl.edu.hotelmanager;
    exports cl.edu.hotelmanager.model;
    opens cl.edu.hotelmanager.ui to javafx.fxml;
}
