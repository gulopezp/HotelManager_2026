package cl.edu.hotelmanager.dao;
import cl.edu.hotelmanager.db.ConexionBD;
import cl.edu.hotelmanager.model.*;
import java.sql.*;
import java.util.*;

public final class JdbcReservaDAO implements ReservaDAO {
    private static final String SELECT = """
        SELECT r.id AS reserva_id,r.huesped,r.documento,r.fecha_entrada,r.fecha_salida,
               h.id,h.codigo,h.numero,h.capacidad,h.tipo,h.caracteristica,
               p.id AS piso_id,p.numero AS piso_numero
        FROM reservas r JOIN habitaciones h ON h.id=r.habitacion_id
        JOIN pisos p ON p.id=h.piso_id ORDER BY r.fecha_entrada DESC,r.id DESC
        """;
    @Override public List<Reserva> obtenerTodas(){
        try(Connection c=ConexionBD.abrir();PreparedStatement ps=c.prepareStatement(SELECT);
            ResultSet rs=ps.executeQuery()){
            List<Reserva> reservas=new ArrayList<>();
            while(rs.next()) reservas.add(new Reserva(rs.getLong("reserva_id"),rs.getString("huesped"),
                rs.getString("documento"),JdbcHabitacionDAO.desdeFila(rs),
                rs.getDate("fecha_entrada").toLocalDate(),rs.getDate("fecha_salida").toLocalDate()));
            return reservas;
        }catch(SQLException e){throw new PersistenciaException("No se pudieron consultar las inscripciones.",e);}
    }
    private static void comprobarDisponibilidad(Connection c,Reserva r,long excluirId) throws SQLException {
        // Bloqueo por habitación para serializar dos intentos concurrentes de reservar el mismo espacio.
        try(PreparedStatement lock=c.prepareStatement("SELECT id FROM habitaciones WHERE id=? FOR UPDATE")){
            lock.setLong(1,r.getHabitacion().getId());
            try(ResultSet rs=lock.executeQuery()) {if(!rs.next()) throw new SQLException("La habitación ya no existe.");}
        }
        String sql="SELECT COUNT(*) FROM reservas WHERE habitacion_id=? AND fecha_entrada < ? AND fecha_salida > ? AND id<>?";
        try(PreparedStatement ps=c.prepareStatement(sql)){
            ps.setLong(1,r.getHabitacion().getId());ps.setDate(2,java.sql.Date.valueOf(r.getSalida()));
            ps.setDate(3,java.sql.Date.valueOf(r.getEntrada()));ps.setLong(4,excluirId);
            try(ResultSet rs=ps.executeQuery()){
                rs.next();if(rs.getInt(1)>0) throw new PersistenciaException("La habitación ya está reservada en esas fechas.");
            }
        }
    }
    @Override public Reserva insertar(Reserva r){
        try(Connection c=ConexionBD.abrir()) {
            c.setAutoCommit(false);
            try {
                comprobarDisponibilidad(c,r,-1);
                String sql="INSERT INTO reservas(huesped,documento,habitacion_id,fecha_entrada,fecha_salida) VALUES (?,?,?,?,?)";
                try(PreparedStatement ps=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1,r.getHuesped());ps.setString(2,r.getDocumento());
                    ps.setLong(3,r.getHabitacion().getId());ps.setDate(4,java.sql.Date.valueOf(r.getEntrada()));
                    ps.setDate(5,java.sql.Date.valueOf(r.getSalida()));
                    if(ps.executeUpdate()!=1) throw new SQLException("No se insertó la inscripción.");
                    try(ResultSet keys=ps.getGeneratedKeys()) {
                        if(!keys.next()) throw new SQLException("No se obtuvo el ID generado.");
                        Reserva creada=r.conId(keys.getLong(1));c.commit();return creada;
                    }
                }
            }catch(SQLException|RuntimeException e){c.rollback();throw e;}
        }catch(SQLException e){throw new PersistenciaException("No se pudo registrar la estadía.",e);}
    }
    @Override public void actualizar(Reserva r){
        if(r.getId()<1) throw new PersistenciaException("Selecciona una inscripción existente.");
        try(Connection c=ConexionBD.abrir()) {
            c.setAutoCommit(false);
            try {
                comprobarDisponibilidad(c,r,r.getId());
                String sql="UPDATE reservas SET huesped=?,documento=?,habitacion_id=?,fecha_entrada=?,fecha_salida=? WHERE id=?";
                try(PreparedStatement ps=c.prepareStatement(sql)){
                    ps.setString(1,r.getHuesped());ps.setString(2,r.getDocumento());
                    ps.setLong(3,r.getHabitacion().getId());ps.setDate(4,java.sql.Date.valueOf(r.getEntrada()));
                    ps.setDate(5,java.sql.Date.valueOf(r.getSalida()));ps.setLong(6,r.getId());
                    if(ps.executeUpdate()!=1) throw new PersistenciaException("No se encontró la inscripción para editar.");
                }
                c.commit();
            }catch(SQLException|RuntimeException e){c.rollback();throw e;}
        }catch(SQLException e){throw new PersistenciaException("No se pudo actualizar la inscripción.",e);}
    }
    @Override public void eliminar(long id){
        String sql="DELETE FROM reservas WHERE id=?";
        try(Connection c=ConexionBD.abrir(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setLong(1,id);
            if(ps.executeUpdate()!=1) throw new PersistenciaException("No se encontró la inscripción para eliminar.");
        }catch(SQLException e){throw new PersistenciaException("No se pudo eliminar la inscripción.",e);}
    }
}
