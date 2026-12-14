package cl.edu.hotelmanager.db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/** Solo esta clase conoce la configuración JDBC. Credenciales reales mediante variables de entorno. */
public final class ConexionBD {
    private ConexionBD(){}
    public static Connection abrir() throws SQLException {
        String url = System.getenv().getOrDefault("HOTEL_DB_URL", "jdbc:mysql://127.0.0.1:3306/hotelmanager?useSSL=false&serverTimezone=America/Santiago");
        String usuario = System.getenv().getOrDefault("HOTEL_DB_USER", "root");
        String clave = System.getenv().getOrDefault("HOTEL_DB_PASSWORD", "");
        return DriverManager.getConnection(url, usuario, clave);
    }
}
