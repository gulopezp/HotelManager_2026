# Checklist y defensa EFT DSY1102

## Pruebas manuales
1. Ejecutar `hotelmanager.sql` en MySQL/XAMPP; comprobar 3 pisos y 6 habitaciones.
2. Ejecutar aplicación; la tabla de inscripciones debe estar vacía sin errores.
3. Crear Camila Fuentes, 12.345.678-9, HAB-E101, entrada 2027-01-05, salida 2027-01-07. Total esperado: $99.000.
4. Escribir `Camila` en Buscar y comprobar filtrado inmediato.
5. Editar la inscripción y elegir HAB-S301 para esas fechas. Total esperado: $172.500.
6. Cerrar y abrir; verificar que se mantiene el cambio.
7. Intentar duplicar una reserva de HAB-S301 para 2027-01-06 a 2027-01-08: debe rechazarse por solapamiento.
8. Intentar salida igual a entrada: mensaje claro y sin guardar.
9. Eliminar el registro; verificar en la BD que desapareció.
10. Detener MySQL, abrir aplicación y comprobar mensaje de error sin caída de ventana.

## Consultas útiles
```sql
USE hotelmanager;
SELECT * FROM pisos;
SELECT * FROM habitaciones;
SELECT * FROM reservas;
SELECT r.id,r.huesped,h.codigo,p.numero AS piso,r.fecha_entrada,r.fecha_salida
  FROM reservas r JOIN habitaciones h ON h.id=r.habitacion_id
  JOIN pisos p ON p.id=h.piso_id;
```

## Defensa: preguntas y ubicación de evidencias
- **¿Qué es herencia?** `model/Habitacion.java` y tres subclases.
- **¿Dónde está el polimorfismo?** `calcularTarifaNoche()`; ejecutar mismo método con tres subtipos.
- **¿Dónde hay interfaz?** `Tarificable.java` (no confundir con DAO).
- **¿Sobrecarga?** `calcularTotal(noches)` y `calcularTotal(noches,descuentoPorcentaje)`.
- **¿Colaboración?** Reserva contiene referencia a Habitacion, y esta a Piso.
- **¿Colección tipada?** `List<Reserva>` y `ObservableList<Reserva>`.
- **¿FXML?** `views/MainView.fxml`, `views/ReservaForm.fxml`; `fx:id`, `fx:controller` y `@FXML`.
- **¿Filtro en tiempo real?** `FilteredList` y listener del campo `filtro`.
- **¿Ventana secundaria?** `MainController.abrirFormulario`, `FormController.preparar`.
- **¿Repository y DAO?** `HotelRepository` delega a interfaces e implementaciones JDBC.
- **¿PreparedStatement?** `JdbcReservaDAO`, parámetros `?` asignados con `setString`, `setDate`, etc.
- **¿Integridad relacional?** `hotelmanager.sql`, FK de habitaciones a pisos y reservas a habitaciones.
- **¿Persistencia?** reiniciar JavaFX y consultar `reservas`.
- **¿Error específico?** `PersistenciaException` y `IllegalArgumentException`.
- **¿Git?** mostrar commits reales de cada integrante, rama fusionada y `.gitignore`.

## Orden de presentación (documento de orientación)
1. Caso y objetivo (45 s).
2. Alcance y requisitos (1 min 15 s).
3. EA1 y diagrama de clases (2 min).
4. EA2 y MVC (2 min).
5. EA3 y MER (2 min).
6. Demostración en vivo (3 min).
7. Git y cierre (1 min).

Ambos integrantes deben poder defender todas las capas; no leer texto durante la exposición.
