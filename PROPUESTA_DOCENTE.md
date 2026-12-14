# Ficha del caso: HotelManager

**Nombre:** HotelManager — Inscripciones de estadías de un hotel.
**Usuario principal:** recepcionista de un hotel.

## Problema en una frase
La persona encargada de recepción necesita registrar y encontrar inscripciones de estadías porque llevarlas en registros manuales dificulta consultar disponibilidad y mantener la información actualizada.

## Registro principal y CRUD
- **Crear:** inscribir un huésped con documento, habitación, fecha de entrada y salida.
- **Consultar:** ver todas las inscripciones y buscar en tiempo real por huésped, documento, habitación o piso.
- **Actualizar:** modificar los datos y comprobar que el cambio permanece después de reiniciar.
- **Eliminar:** cancelar/eliminar una inscripción previa confirmación.
- **Regla verificable:** una habitación no puede tener estadías con fechas superpuestas; la salida debe ser posterior a la entrada.

## EA1
Clase abstracta `Habitacion`, subtipos `Estandar`, `Superior` y `Suite`, interfaz `Tarificable`, colaboración `Reserva -> Habitacion -> Piso` y polimorfismo en `calcularTarifaNoche`.

## EA2
`MainView.fxml`: tabla, barra de búsqueda y CRUD. `ReservaForm.fxml`: ventana secundaria para alta/edición, validación, selección de habitación y cálculo dinámico.

## EA3
MySQL: `pisos`, `habitaciones`, `reservas`. JDBC parametrizado, `HotelRepository`, interfaces DAO y DAO concretos, claves foráneas y persistencia.

## Alcance acordado
**Incluye:** inventario precargado de seis habitaciones y CRUD completo de inscripciones.
**Excluye:** facturación, cobros, pagos, limpieza, múltiples hoteles, autenticación, creación de habitaciones desde la interfaz y validación oficial del dígito verificador del RUT.

**Importante:** entregar al docente esta ficha para obtener aprobación del caso *antes de usarlo como trabajo de evaluación*. No se declara como caso aprobado todavía.
