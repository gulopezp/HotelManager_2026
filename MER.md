# MER normalizado (3FN)

```mermaid
erDiagram
    PISOS ||--o{ HABITACIONES : contiene
    HABITACIONES ||--o{ RESERVAS : registra
    PISOS {
       bigint id PK
       int numero UK
    }
    HABITACIONES {
       bigint id PK
       varchar codigo UK
       int numero
       bigint piso_id FK
       int capacidad
       enum tipo
       boolean caracteristica
    }
    RESERVAS {
       bigint id PK
       varchar huesped
       varchar documento
       bigint habitacion_id FK
       date fecha_entrada
       date fecha_salida
    }
```

- Una habitación pertenece a un piso; un piso tiene varias habitaciones.
- Una inscripción referencia exactamente una habitación; la habitación puede tener múltiples inscripciones en **fechas distintas**.
- `caracteristica` representa aire acondicionado, vista al mar o jacuzzi, dependiendo de `tipo`. Es una simplificación controlada para limitar el alcance del proyecto.
- No se guarda `total` ni `noches`: son datos derivados en Java del tipo de habitación y las fechas.
- La tarifa se calcula por polimorfismo y no es un atributo duplicado en SQL.
- Los datos de pisos y habitaciones se precargan; solo `reservas` se modifica desde el formulario de esta versión.
