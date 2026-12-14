package cl.edu.hotelmanager.dao;
import cl.edu.hotelmanager.db.ConexionBD;
import cl.edu.hotelmanager.model.*;
import java.sql.*;
import java.util.*;
public final class JdbcHabitacionDAO implements HabitacionDAO {
    private static final String SQL = """
        SELECT h.id,h.codigo,h.numero,h.capacidad,h.tipo,h.caracteristica,
               p.id AS piso_id,p.numero AS piso_numero
        FROM habitaciones h JOIN pisos p ON p.id=h.piso_id
        ORDER BY p.numero,h.numero
        """;
    @Override public List<Habitacion> obtenerTodas() {
        try(Connection c=ConexionBD.abrir(); PreparedStatement ps=c.prepareStatement(SQL);
            ResultSet rs=ps.executeQuery()) {
            List<Habitacion> resultado=new ArrayList<>();
            while(rs.next()) resultado.add(desdeFila(rs));
            return resultado;
        } catch(SQLException e){throw new PersistenciaException("No se pudieron consultar las habitaciones. Revisa MySQL/XAMPP.",e);}
    }
    static Habitacion desdeFila(ResultSet rs) throws SQLException {
        long id=rs.getLong("id");String codigo=rs.getString("codigo");
        int numero=rs.getInt("numero"), capacidad=rs.getInt("capacidad");
        Piso piso=new Piso(rs.getLong("piso_id"),rs.getInt("piso_numero"));
        boolean extra=rs.getBoolean("caracteristica");
        return switch(rs.getString("tipo")) {
            case "ESTANDAR" -> new Estandar(id,codigo,numero,piso,capacidad,extra);
            case "SUPERIOR" -> new Superior(id,codigo,numero,piso,capacidad,extra);
            case "SUITE" -> new Suite(id,codigo,numero,piso,capacidad,extra);
            default -> throw new SQLException("Tipo de habitación desconocido en BD.");
        };
    }
}
