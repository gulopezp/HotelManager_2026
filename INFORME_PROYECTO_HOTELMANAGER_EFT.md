# HOTELMANAGER
## Informe integral del proyecto, documentación técnica y guía de defensa

**Asignatura:** DSY1102 — Programación Orientada a Objetos  
**Evaluación:** Evaluación Final Transversal (EFT), encargo con defensa  
**Carrera:** Ingeniería en Informática  
**Proyecto:** HotelManager — Sistema de inscripción de estadías  
**Lenguaje y plataforma:** Java 21, JavaFX 21.0.6, Maven, JDBC y MySQL  
**IDE de referencia:** IntelliJ IDEA  
**Integrante 1:** Guillermo López Ponce  
**Integrante 2:** [COMPLETAR NOMBRE REAL]  
**Docente:** [COMPLETAR, SI CORRESPONDE]  
**Repositorio público:** [COMPLETAR URL REAL]  
**Fecha de entrega:** [COMPLETAR]  
**Aprobación del caso por el docente:** [PENDIENTE / FECHA Y EVIDENCIA]

> **Propósito de este archivo:** servir como documento maestro para explicar el proyecto, generar el PPT y preparar la defensa. No reemplaza la presentación, el código, el MER ni la entrega ZIP. Las afirmaciones técnicas siguientes se contrastaron con los archivos del proyecto `HotelManager_EFT` disponibles; la ejecución en el computador de los integrantes y los resultados de pruebas de integración deben verificarse y documentarse con evidencia real.

---

# ÍNDICE

1. Fuentes y requisitos oficiales
2. Resumen ejecutivo
3. Ficha para aprobación del caso
4. Problema, contexto y justificación
5. Objetivos, alcance y límites
6. Actores, procesos y casos de uso
7. Requerimientos funcionales y no funcionales
8. Reglas de negocio y tarifas
9. Arquitectura y estructura de directorios
10. EA1: diseño orientado a objetos
11. EA2: interfaz JavaFX y patrón MVC
12. EA3: MySQL, MER y persistencia
13. Recorridos completos de CRUD
14. Validación, integridad, seguridad y limitaciones
15. Datos y escenarios de demostración
16. Plan de pruebas y registro de evidencias
17. Instalación, ejecución y diagnóstico
18. Git, colaboración y control de versiones
19. Guion detallado de las siete diapositivas
20. Preguntas de defensa y respuestas explicadas
21. Matriz de trazabilidad EA1–EA3
22. Riesgos, pendientes y mejoras futuras
23. Conclusiones
24. Listas de verificación antes de entregar
25. Anexos técnicos

---

# 1. Fuentes y requisitos oficiales

## 1.1. Documentos base

Este informe toma como base los archivos entregados para la EFT:

- **`Documento.pdf` — “Examen final DSY1102 — Programación Orientada a Objetos. Evaluación Final Transversal · Encargo con defensa”.** Define las condiciones de trabajo en pareja, aprobación previa del caso, EA1/EA2/EA3, Git, pruebas, entrega y defensa.
- **`Documento2.pdf` — “EFT DSY1102 — Guía para definir el proyecto y preparar la defensa”.** Orienta el problema, el alcance y el caso de negocio, propone siete láminas y detalla las preguntas que ambos integrantes deben poder responder.
- **Proyecto `HotelManager_EFT` inspeccionado:** código Java, vistas FXML, `hotelmanager.sql`, `pom.xml`, documentación y pruebas de modelo. Las rutas citadas corresponden al proyecto revisado y pueden variar si los integrantes continúan editándolo.

## 1.2. Condiciones que efectivamente señala el documento del examen

| Tema | Instrucción del examen | Implicación para HotelManager |
|---|---|---|
| Modalidad | Trabajo en pareja | Ambos integrantes deben contribuir y comprender el sistema. |
| Tiempo | 5 horas asignadas a la EFT, según pauta | Ensayar el flujo central; evitar funcionalidad fuera del alcance. |
| Ponderación | EFT equivale al 40 % de la nota de asignatura | Cumplir tanto producto como defensa. |
| Composición de EFT | 40 % grupal y 60 % individual | La defensa individual tiene mayor peso dentro de la EFT. |
| Presentación | Hasta 15 minutos | Preparar las siete láminas propuestas y una demostración breve. |
| Aprobación | Caso aprobado por docente antes de programar | **No asumir aprobación**; presentar la ficha del caso. |
| Inicio | La aplicación debe compilar, ejecutarse y conectarse | Verificar JDK, JavaFX, Maven y MySQL con anticipación. |
| EA1 | POO, atributos privados, constructores, herencia, interfaz, sobrecarga, colecciones y excepciones | Mostrar clases y métodos concretos del proyecto. |
| EA2 | JavaFX, FXML, Scene Builder, MVC, tabla observable, filtro en vivo y ventana secundaria | Mostrar `MainView.fxml` y `ReservaForm.fxml`. |
| EA3 | MER normalizado, JDBC, DAO, Repository, PreparedStatement, CRUD | Explicar el recorrido hasta MySQL. |
| Git | Repositorio público, commits de ambas personas, rama fusionada | No atribuir commits a quien no los hizo. |
| ZIP | Debe incluir proyecto, `hotelmanager.sql`, MER y carpeta oculta `.git` | Revisar la compresión antes de AVA. |
| Defensa | Sin leer apuntes ni diapositivas; sorteo de exposición | Ensayar explicaciones con el código abierto. |

**Precisión:** la guía propone siete láminas para preparar la presentación; el documento del examen exige la defensa, pero no solicita explícitamente un informe formal Word/PDF. Este Markdown es material adicional de trabajo y coordinación.

---

# 2. Resumen ejecutivo

**HotelManager** es una aplicación de escritorio para registrar y administrar inscripciones de estadías en un hotel. La utiliza principalmente una persona de recepción, quien necesita identificar al huésped, asignar una habitación, indicar fechas de entrada y salida, estimar el valor de la estadía y mantener el registro actualizado.

El sistema dispone de habitaciones precargadas de tres categorías: **Estándar**, **Superior** y **Suite**. Cada categoría comparte propiedades comunes —identificador, código, número, piso y capacidad—, pero calcula una tarifa por noche diferente según sus características: aire acondicionado, vista al mar o jacuzzi.

El **registro principal que se crea, consulta, modifica y elimina es la inscripción o reserva**, no la habitación. Las habitaciones son un catálogo inicial cargado desde MySQL. Las reservas se administran desde JavaFX y se almacenan en una base relacional.

La solución demuestra:

- **EA1:** diseño mediante clases, colaboración de objetos, encapsulamiento, herencia, polimorfismo, interfaz, sobrecarga, colecciones y excepciones.
- **EA2:** dos vistas FXML, controladores, edición en ventana modal, controles enlazados mediante `@FXML`, tabla observable y búsqueda inmediata.
- **EA3:** conexión centralizada, interfaces DAO, implementaciones JDBC, Repository, SQL parametrizado, transacciones e integridad referencial.

**Valor práctico:** reemplaza un registro manual o disperso de estadías por una consulta centralizada, permite reutilizar la información al reiniciar la aplicación y reduce el riesgo de asignar la misma habitación a dos estadías con noches superpuestas.

**Límite deliberado:** no implementa pagos, facturas, acceso de múltiples perfiles, check-in/check-out operativo ni administración de habitaciones desde la interfaz. Tampoco verifica oficialmente el dígito verificador chileno del RUT.

---

# 3. Ficha para aprobación del caso

## 3.1. Nombre y usuario

- **Nombre:** HotelManager — Inscripciones de estadías.
- **Usuario principal:** personal de recepción de un hotel.
- **Usuarios secundarios:** administración del hotel, como consumidor de la información registrada.

## 3.2. Problema en una frase

> La persona encargada de recepción necesita registrar, consultar y actualizar estadías de huéspedes porque los registros manuales o dispersos dificultan conocer la ocupación, evitar conflictos de fechas y conservar la información actualizada.

La situación manual es una **hipótesis del caso académico**, no un diagnóstico de un hotel real.

## 3.3. Operación principal

El usuario registra el nombre y documento de un huésped, selecciona una habitación del catálogo, define entrada y salida, revisa el total calculado y guarda la inscripción. También puede buscar, modificar y eliminar registros existentes.

## 3.4. Regla observable

La fecha de salida debe ser posterior a la de entrada. Una habitación no puede asignarse a dos inscripciones con períodos de noches superpuestos. El sistema calcula una tarifa distinta según la clase de habitación.

## 3.5. Entidades y persistencia

- `Piso`: nivel del edificio.
- `Habitacion`: clase abstracta para atributos compartidos.
- `Estandar`, `Superior`, `Suite`: subtipos de habitación.
- `Reserva`: inscripción de una estadía y sus fechas.
- Tablas SQL: `pisos`, `habitaciones`, `reservas`.

## 3.6. Evidencias que se pueden demostrar

Registro que aparece en `TableView`, búsqueda por huésped/documento/habitación/piso, edición que permanece al reiniciar, cálculo de tarifa, validación de fechas, rechazo de solapamiento y eliminación confirmada desde la interfaz y MySQL.

## 3.7. Alcance fuera del proyecto

Procesamiento de pagos, facturación, autenticación, mantenimiento/limpieza, inventario completo de huéspedes, reservas grupales y modificación del catálogo de habitaciones mediante formularios.

## 3.8. Aprobación

**Estado:** pendiente de completar con la respuesta real del docente. No afirmar que el caso está aprobado si todavía no lo ha confirmado.

---

# 4. Problema, contexto y justificación

## 4.1. Contexto de negocio

La operación diaria de un hotel involucra habitaciones, categorías, fechas y huéspedes. La recepción debe conocer qué habitación corresponde a cada estadía, cuántas noches se contrataron y qué importe resulta de la tarifa de esa habitación. Una solución centralizada facilita consultar inscripciones actuales e históricas.

## 4.2. Problemas que aborda

1. Dificultad para encontrar una inscripción a partir del nombre o documento del huésped.
2. Riesgo de asignar una misma habitación para intervalos de fechas coincidentes.
3. Errores de cálculo manual cuando distintas categorías poseen precios diferentes.
4. Pérdida de consistencia si los datos se guardan solo temporalmente en memoria.
5. Mayor esfuerzo para editar o corregir la información de una estadía.

## 4.3. Por qué es apropiado para DSY1102

El problema se adapta a la orientación a objetos porque las habitaciones comparten información y presentan comportamiento diferente. Es adecuado para JavaFX por el formulario, la tabla y la navegación entre ventanas. La persistencia relacional se justifica mediante pisos, habitaciones y reservas conectados por claves foráneas. La complejidad queda acotada para una demostración de tiempo limitado.

## 4.4. Beneficiarios

- **Recepcionista:** consulta y registra información con menos pasos manuales.
- **Administrador:** puede verificar el registro almacenado y explicar sus reglas.
- **Equipo desarrollador:** demuestra dominio de EA1, EA2 y EA3 en una aplicación integrada.

---

# 5. Objetivos, alcance y límites

## 5.1. Objetivo general

Desarrollar una aplicación de escritorio Java/JavaFX que permita administrar inscripciones de estadías hoteleras, aplicando principios de programación orientada a objetos, el patrón MVC y persistencia en MySQL a través de Repository y DAO.

## 5.2. Objetivos específicos

1. Modelar categorías de habitaciones usando clase abstracta, subclases e interfaz de tarificación.
2. Definir reglas que validen huéspedes, habitaciones y fechas.
3. Implementar ventanas de consulta y formulario de edición en JavaFX.
4. Incorporar una búsqueda que actualice la tabla mientras se escribe.
5. Diseñar un MER relacional con claves primarias, foráneas y restricciones.
6. Implementar consultas parametrizadas y CRUD persistente mediante JDBC.
7. Evitar solapamientos de reservas de una habitación.
8. Preparar pruebas, documentación y defensa técnica del trabajo.

## 5.3. Incluido en la versión analizada

- Catálogo SQL inicial de tres pisos y seis habitaciones.
- Cálculo de tarifa y total por noches.
- CRUD de reservas (inscripciones).
- Búsqueda local de reservas visibles.
- Ventana secundaria para crear y editar.
- Confirmación antes de eliminar.
- Bloqueo de fechas superpuestas al guardar o actualizar.
- Mensajes de errores esperados.

## 5.4. Excluido

- CRUD de pisos o habitaciones desde JavaFX.
- Asignación automática de habitaciones por disponibilidad.
- Gestión separada y única de personas/huéspedes.
- Validación formal del dígito verificador del RUT.
- Pagos, recibos, facturas, promociones y descuentos desde UI.
- Autenticación, permisos y auditoría de operadores.
- Consulta de disponibilidad visible antes de guardar.
- Alta concurrencia distribuida y despliegue productivo.

**Consecuencia:** se puede elegir una habitación ocupada en la lista y recién al intentar guardar se notifica el conflicto. No confundir esa restricción de escritura con filtrado anticipado de disponibilidad.

---

# 6. Actores, procesos y casos de uso

## 6.1. Actor principal

**Recepcionista:** utiliza la ventana principal para ver y buscar inscripciones y el formulario secundario para registrarlas o actualizarlas.

## 6.2. Casos de uso

| ID | Caso de uso | Acción del usuario | Resultado esperado |
|---|---|---|---|
| CU-01 | Consultar inscripciones | Abre la aplicación | Se consultan los registros MySQL y se muestran en la tabla. |
| CU-02 | Registrar inscripción | Completa formulario y guarda | Nueva fila en `reservas`, identificador generado y tabla actualizada. |
| CU-03 | Buscar inscripción | Escribe nombre, documento, código o piso | La tabla se filtra inmediatamente. |
| CU-04 | Editar inscripción | Selecciona fila, edita y guarda | Se actualiza el registro existente por su ID. |
| CU-05 | Eliminar inscripción | Selecciona y confirma | Se elimina la fila persistida. |
| CU-06 | Calcular total | Selecciona habitación y fechas | Se muestran noches y tarifa estimada. |
| CU-07 | Rechazar fechas inválidas | Salida igual o anterior a entrada | Error y no guardado. |
| CU-08 | Evitar doble ocupación | Intenta registrar otra reserva superpuesta | Se rechaza la escritura. |
| CU-09 | Reportar fallo de BD | MySQL está apagado | Mensaje visible sin pretender que el registro se guardó. |

## 6.3. Flujo normal de inscripción

```mermaid
flowchart TD
    A[Recepcionista abre HotelManager] --> B[Vista principal]
    B --> C[Selecciona Nueva inscripción]
    C --> D[Formulario secundario]
    D --> E[Ingresa huésped, documento, habitación y fechas]
    E --> F{¿Datos válidos?}
    F -- No --> G[Mostrar mensaje y conservar formulario]
    G --> E
    F -- Sí --> H[Repository]
    H --> I[ReservaDAO vía JDBC]
    I --> J{¿Habitación libre para el intervalo?}
    J -- No --> K[Informar conflicto]
    K --> E
    J -- Sí --> L[INSERT en MySQL y COMMIT]
    L --> M[Cerrar formulario y recargar tabla]
```

## 6.4. Flujo de consulta y edición

Se selecciona una reserva de la tabla; el botón Editar abre un formulario en modo edición; los valores originales se trasladan a los controles. El usuario modifica datos y guarda. Se mantiene el ID del registro para realizar `UPDATE`, y al cerrar el formulario se recupera nuevamente la lista desde la base.

---

# 7. Requerimientos funcionales y no funcionales

## 7.1. Requerimientos funcionales

| Código | Requerimiento | Evidencia observable | Estado en código |
|---|---|---|---|
| RF-01 | Consultar reservas | Tabla al iniciar/actualizar | Implementado |
| RF-02 | Inscribir estadía | Guardar desde formulario | Implementado |
| RF-03 | Editar estadía | Cambiar registro por ID | Implementado |
| RF-04 | Eliminar estadía | Confirmación y borrado | Implementado |
| RF-05 | Buscar por huésped | Filtro en vivo | Implementado |
| RF-06 | Buscar por documento | Filtro en vivo | Implementado |
| RF-07 | Buscar por habitación | Filtro en vivo | Implementado |
| RF-08 | Buscar por piso | Comparación textual exacta del número de piso | Implementado |
| RF-09 | Mostrar costo estimado | Cálculo a partir de noches y subtipo | Implementado |
| RF-10 | Validar campos esenciales | Error para blanco, nulo o fechas inválidas | Implementado |
| RF-11 | Evitar solapamiento | Consulta transaccional de conflicto | Implementado al guardar |
| RF-12 | Conservar cambios al reiniciar | Lectura desde MySQL | Diseñado; verificar en ambiente final |
| RF-13 | Mostrar habitaciones libres antes de guardar | Solo habitaciones disponibles en selector | No implementado |
| RF-14 | Validar RUT chileno con DV | Rechazo de RUT inválido | No implementado |
| RF-15 | Prohibir doble inscripción del mismo documento | Advertencia o regla por huésped | No implementado |

## 7.2. Requerimientos no funcionales

| Código | Criterio | Implementación/observación |
|---|---|---|
| RNF-01 | Modularidad | Paquetes `model`, `ui`, `repository`, `dao`, `db`. |
| RNF-02 | Legibilidad | Clases y métodos en Java con responsabilidades separadas. |
| RNF-03 | Integridad | Relaciones FK, fechas válidas y control de conflicto transaccional. |
| RNF-04 | Seguridad de consultas | `PreparedStatement` con parámetros, sin concatenar entrada en SQL. |
| RNF-05 | Persistencia | Datos guardados en MySQL, no en JSON. |
| RNF-06 | Usabilidad | FXML, tabla, búsqueda y mensajes en la interfaz. |
| RNF-07 | Portabilidad | Maven y JDBC; ejecutar sobre JDK compatible. |
| RNF-08 | Mantenibilidad | DAO desacoplado del controlador por medio de Repository. |
| RNF-09 | Control de versiones | Git y `.gitignore`, sujetos a uso real por el equipo. |
| RNF-10 | Privacidad | Deben usarse datos ficticios en la demo y no divulgar credenciales. |

---

# 8. Reglas de negocio y tarifas

## 8.1. Categorías del hotel

| Tipo | Condición | Precio base | Recargo | Tarifa final |
|---|---|---:|---:|---:|
| Estándar | Sin aire acondicionado | $45.000 | — | $45.000 |
| Estándar | Con aire acondicionado | $45.000 | 10 % | $49.500 |
| Superior | Sin vista al mar | $75.000 | — | $75.000 |
| Superior | Con vista al mar | $75.000 | 15 % | $86.250 |
| Suite | Sin jacuzzi | $150.000 | — | $150.000 |
| Suite | Con jacuzzi | $150.000 | 20 % | $180.000 |

Las tarifas se expresan en pesos chilenos y representan **reglas ficticias definidas para el proyecto académico**, no precios reales de hotelería.

## 8.2. Cálculo de noches

`noches = DAYS.between(fechaEntrada, fechaSalida)`.

Ejemplo: entrada 13/12/2026, salida 18/12/2026 = **5 noches**.

## 8.3. Cálculo del total

`total = calcularTarifaNoche() × noches`.

Ejemplo: Superior con vista al mar, 5 noches = $86.250 × 5 = **$431.250**.

El método de descuento sobrecargado existe en `Tarificable`, pero **no hay un campo de descuentos en la interfaz actual**. Es una capacidad demostrable del modelo, no una función comercial ofrecida por la ventana.

## 8.4. Validaciones del modelo

- `Habitacion`: código no vacío, número y capacidad positivos y piso obligatorio.
- `Piso`: número mayor que cero.
- `Reserva`: huésped y documento no vacíos, habitación no nula, fechas presentes y salida posterior a entrada.
- `Tarificable.calcularTotal`: al menos una noche; con descuento, porcentaje de 0 a 100.
- Superposición de fechas: rechazo cuando una reserva existente cumple `existente.entrada < nueva.salida` y `existente.salida > nueva.entrada` para la misma habitación.

## 8.5. Interpretación del solapamiento

Reserva A: 13 al 18 de diciembre.

| Nueva entrada | Nueva salida | ¿Coincide alguna noche? | Resultado esperado |
|---|---|---|---|
| 15/12 | 20/12 | Sí | Rechazar |
| 13/12 | 18/12 | Sí | Rechazar |
| 10/12 | 14/12 | Sí | Rechazar |
| 18/12 | 21/12 | No | Permitir |
| 10/12 | 13/12 | No | Permitir |

La salida es límite exclusivo: una nueva persona puede ingresar el mismo día en que la anterior abandona la habitación.

## 8.6. Identidad del huésped: aclaración necesaria

El modelo guarda `huesped` y `documento` como textos dentro de `reservas`. **No existe tabla de huéspedes ni restricción única por documento.** Por tanto, el mismo documento puede participar en múltiples inscripciones incluso con fechas coincidentes, siempre que no exista conflicto de ocupación para la habitación elegida. Esta es una decisión/limitación del alcance que debe explicarse sin afirmar que el sistema deduplica pacientes o huéspedes.

---

# 9. Arquitectura y directorios

## 9.1. Stack tecnológico real

| Componente | Tecnología | Responsabilidad |
|---|---|---|
| Lenguaje | Java 21 | Lógica y tipos de objetos |
| Interfaz | JavaFX 21.0.6 | Ventanas, tabla, formularios y eventos |
| Diseño de vistas | FXML y CSS | Estructura y presentación |
| Build | Maven | Dependencias, compilación y pruebas |
| Datos | MySQL (o MariaDB compatible en XAMPP, sujeto a prueba) | Almacenamiento relacional |
| Acceso a datos | JDBC / MySQL Connector/J 8.4.0 | Ejecución SQL |
| Pruebas de modelo | JUnit Jupiter 5.11.4 | Reglas y comportamiento de objetos |
| Versionado | Git | Historial y colaboración |

## 9.2. Flujo de dependencias

```mermaid
flowchart TB
  U[Recepcionista] --> V[FXML / JavaFX]
  V --> C[MainController / FormController]
  C --> R[HotelRepository]
  R --> HD[HabitacionDAO]
  R --> RD[ReservaDAO]
  HD --> JH[JdbcHabitacionDAO]
  RD --> JR[JdbcReservaDAO]
  JH --> CON[ConexionBD]
  JR --> CON
  CON --> DB[(MySQL hotelmanager)]
  C --> M[Reserva / Habitacion / Piso]
  JH --> M
  JR --> M
```

Los controladores no definen SQL; llaman a `HotelRepository`. El Repository tiene referencias a **interfaces** DAO; las implementaciones JDBC contienen las consultas. Las entidades del modelo contienen las validaciones y el cálculo de negocio.

## 9.3. Estructura del proyecto revisado

```text
HotelManager_EFT/
├── .git/                         # Historial local Git (revisar commits reales)
├── .gitignore
├── pom.xml
├── hotelmanager.sql
├── README.md
├── docs/
│   ├── MER.md
│   ├── PROPUESTA_DOCENTE.md
│   └── PRUEBAS_Y_DEFENSA.md
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── module-info.java
    │   │   └── cl/edu/hotelmanager/
    │   │       ├── App.java
    │   │       ├── Launcher.java
    │   │       ├── model/
    │   │       │   ├── Habitacion.java
    │   │       │   ├── Estandar.java
    │   │       │   ├── Superior.java
    │   │       │   ├── Suite.java
    │   │       │   ├── Piso.java
    │   │       │   ├── Reserva.java
    │   │       │   └── Tarificable.java
    │   │       ├── dao/
    │   │       │   ├── HabitacionDAO.java
    │   │       │   ├── ReservaDAO.java
    │   │       │   ├── JdbcHabitacionDAO.java
    │   │       │   ├── JdbcReservaDAO.java
    │   │       │   └── PersistenciaException.java
    │   │       ├── repository/HotelRepository.java
    │   │       ├── db/ConexionBD.java
    │   │       └── ui/
    │   │           ├── MainController.java
    │   │           └── FormController.java
    │   └── resources/cl/edu/hotelmanager/
    │       ├── views/MainView.fxml
    │       ├── views/ReservaForm.fxml
    │       └── styles/app.css
    └── test/java/cl/edu/hotelmanager/model/ModeloTest.java
```

## 9.4. Por qué esta división

- `model`: representa negocio, no accede a MySQL ni a botones.
- `ui`: reacciona a eventos e interactúa con JavaFX.
- `repository`: entrega al controlador operaciones de negocio vinculadas a almacenamiento.
- `dao`: interfaces y clases SQL/JDBC.
- `db`: centraliza obtención de conexiones.
- `resources`: separa diseño de vista y estilos del código Java.

---

# 10. EA1: diseño orientado a objetos

## 10.1. Diagrama de clases conceptual

```mermaid
classDiagram
    class Tarificable {
      <<interface>>
      +calcularTarifaNoche() long
      +calcularTotal(noches: long) long
      +calcularTotal(noches: long, descuentoPorcentaje: int) long
    }
    class Habitacion {
      <<abstract>>
      -id: long
      -codigo: String
      -numero: int
      -piso: Piso
      -capacidad: int
      +getTipo() String
      +getCaracteristica() String
    }
    class Estandar {
      -aireAcondicionado: boolean
      +calcularTarifaNoche() long
    }
    class Superior {
      -vistaAlMar: boolean
      +calcularTarifaNoche() long
    }
    class Suite {
      -jacuzzi: boolean
      +calcularTarifaNoche() long
    }
    class Piso {
      -id: long
      -numero: int
    }
    class Reserva {
      -id: long
      -huesped: String
      -documento: String
      -habitacion: Habitacion
      -entrada: LocalDate
      -salida: LocalDate
      +getNoches() long
      +getTotal() long
      +conId(nuevoId: long) Reserva
    }
    Tarificable <|.. Habitacion
    Habitacion <|-- Estandar
    Habitacion <|-- Superior
    Habitacion <|-- Suite
    Habitacion --> Piso : referencia
    Reserva --> Habitacion : seleccionada
```

Este diagrama representa las clases del código inspeccionado. La clase abstracta no se instancia directamente: se construyen `Estandar`, `Superior` y `Suite`.

## 10.2. Encapsulamiento

Los atributos están declarados `private`, muchos `final`, y se consultan mediante métodos como `getCodigo()`, `getPiso()` y `getHuesped()`. Esto evita que otros componentes cambien arbitrariamente los datos y obliga a construir objetos que satisfagan las reglas del constructor.

**Ejemplo concreto:** `Reserva` recibe nombre, documento, `Habitacion`, entrada y salida. Si la salida no es posterior, lanza `IllegalArgumentException`.

## 10.3. Constructor parametrizado

`new Reserva(id, huesped, documento, habitacion, entrada, salida)` construye una inscripción completa con sus datos validados. No se trata de crear un objeto vacío para luego llenar atributos sin control.

## 10.4. Herencia

`Estandar extends Habitacion`, `Superior extends Habitacion` y `Suite extends Habitacion` reutilizan identificador, código, número, piso y capacidad. Cada subtipo solo añade la característica particular.

**Cómo explicarlo:** «La herencia evita repetir atributos comunes y permite tratar a las tres categorías como habitaciones, aunque su cálculo de tarifa sea diferente».

## 10.5. Clase abstracta

`Habitacion` es abstracta porque representa un concepto común sin una tarifa propia única; delega la especificación de `getTipo`, `getCaracteristica` y `calcularTarifaNoche` a sus subtipos.

## 10.6. Interfaz

`Tarificable` exige `calcularTarifaNoche()` y aporta un cálculo total predeterminado. `Habitacion implements Tarificable` obliga a las subclases concretas a proporcionar la tarifa que corresponda.

## 10.7. Polimorfismo y redefinición

La variable puede ser de tipo `Habitacion`, pero el método ejecutado depende del objeto real:

```java
Habitacion a = new Estandar(1, "HAB-E101", 101, new Piso(1, 1), 2, true);
Habitacion b = new Superior(2, "HAB-S301", 301, new Piso(2, 3), 3, true);
Habitacion c = new Suite(3, "HAB-L501", 501, new Piso(3, 5), 4, true);
System.out.println(a.calcularTarifaNoche()); // 49500
System.out.println(b.calcularTarifaNoche()); // 86250
System.out.println(c.calcularTarifaNoche()); // 180000
```

Los tres objetos reciben **el mismo mensaje** `calcularTarifaNoche()`; sus implementaciones devuelven resultados distintos. Eso demuestra polimorfismo, no solo herencia.

## 10.8. Sobrecarga

`Tarificable` define:

```java
calcularTotal(long noches)
calcularTotal(long noches, int descuentoPorcentaje)
```

Se denomina **sobrecarga** porque el mismo nombre tiene firmas diferentes, según la cantidad/tipos de parámetros. No confundir con **sobrescritura**, que redefine el comportamiento de un método heredado.

**Ejemplo:** habitación Estándar con aire, 2 noches = $99.000; con descuento teórico de 10 % = $89.100. Este segundo cálculo existe en el modelo pero no se expone en el formulario.

## 10.9. Colaboración entre objetos

Una `Reserva` posee una referencia a `Habitacion`; esa `Habitacion` contiene una referencia a `Piso`. Así, la inscripción conoce el piso y la tarifa a través del objeto relacionado, sin duplicar esas propiedades en la clase Reserva.

## 10.10. Colecciones tipadas

`List<Habitacion>` y `List<Reserva>` se utilizan para recuperar objetos desde la capa DAO. `ObservableList<Reserva>` en el controlador mantiene los registros de la tabla. `FilteredList<Reserva>` permite mostrar un subconjunto según el texto de búsqueda.

La tipificación impide mezclar accidentalmente una reserva con una habitación dentro de una lista de reservas.

## 10.11. Condiciones y ciclos

- Condiciones en constructores: `if (salida == null || !salida.isAfter(entrada)) ...`.
- Condiciones ternarias en tarifas: `aireAcondicionado ? 49500 : 45000`.
- Ciclo `while (rs.next())` en DAO: recorre filas SQL y construye objetos.
- `stream().filter(...)` en `FormController`: encuentra la habitación de una reserva editada dentro de las opciones.

## 10.12. Excepciones específicas

- `IllegalArgumentException`: datos de modelo inválidos.
- `SQLException`: problemas concretos de JDBC/SQL.
- `PersistenciaException`: traslada errores de persistencia al resto del programa con un mensaje de negocio.
- `IOException`: error al cargar FXML en `MainController`.

No afirmar que toda excepción posible se maneja; se reconocen las que están capturadas expresamente en el código.

## 10.13. Métodos principales del modelo

| Clase | Método | Para qué sirve |
|---|---|---|
| `Habitacion` | `getTipo()` | Identifica categoría concreta. |
| `Habitacion` | `getCaracteristica()` | Expone atributo premium. |
| `Estandar` | `calcularTarifaNoche()` | Devuelve $45.000 o $49.500. |
| `Superior` | `calcularTarifaNoche()` | Devuelve $75.000 o $86.250. |
| `Suite` | `calcularTarifaNoche()` | Devuelve $150.000 o $180.000. |
| `Tarificable` | `calcularTotal(noches)` | Multiplica tarifa y noches. |
| `Tarificable` | `calcularTotal(noches, descuento)` | Ejemplo de sobrecarga. |
| `Reserva` | `getNoches()` | Calcula diferencia entre fechas. |
| `Reserva` | `getTotal()` | Obtiene costo de la estadía. |
| `Reserva` | `conId(nuevoId)` | Devuelve copia con ID de BD. |

---

# 11. EA2: JavaFX, FXML y MVC

## 11.1. Ventana principal

**Archivo:** `src/main/resources/cl/edu/hotelmanager/views/MainView.fxml`.

Elementos observables:

- Título y subtítulo del sistema.
- Botón `+ Nueva inscripción`.
- Campo de búsqueda `filtro`.
- Botones Actualizar, Editar y Eliminar.
- `TableView<Reserva>` con columnas ID, huésped, documento, habitación/tipo, piso, entrada, salida, noches y total.
- Contador de filas visibles y barra de estado.

**Captura recomendada para PPT:** pantalla con al menos tres inscripciones ficticias y una búsqueda escrita.

## 11.2. Formulario secundario

**Archivo:** `src/main/resources/cl/edu/hotelmanager/views/ReservaForm.fxml`.

Incluye nombre, documento/RUT, selección de habitación, detalle de sus características, `DatePicker` de entrada y salida, total estimado, mensaje de error, Cancelar y Guardar inscripción.

El usuario confirmó que en su equipo ajustó la ventana secundaria a aproximadamente `new Scene(root, 610, 650)`. **Este cambio local podría no estar contenido en la copia del proyecto inspeccionada, que conservaba 610 × 570; confirmar la línea real antes de capturar la pantalla final**.

## 11.3. Relación FXML-controlador

FXML define `fx:controller="cl.edu.hotelmanager.ui.MainController"` o `FormController`, los controles tienen `fx:id`, y los métodos del controlador están marcados con `@FXML`.

Ejemplo del mecanismo:

```xml
<Button text="+ Nueva inscripción" onAction="#nueva" />
```

La acción de clic llama a `MainController.nueva()`, que abre el formulario.

## 11.4. Arranque de la aplicación

**`Launcher.java`** permite ejecutar desde IntelliJ. Llama a `Application.launch(App.class, args)`. **`App.java`** extiende `Application`, carga `MainView.fxml`, construye `Scene`, aplica CSS y muestra la ventana principal.

En la copia inspeccionada, la escena principal mide **1100 × 670**. En `module-info.java` se declaran `javafx.controls`, `javafx.fxml`, `java.sql`; se exportan los paquetes necesarios y se abre `cl.edu.hotelmanager.ui` a `javafx.fxml` para que el FXMLLoader acceda a los miembros anotados.

## 11.5. Estado inicial y `initialize()`

`MainController.initialize()` establece políticas de columnas, configura los valores de cada columna, conecta `FilteredList` a la tabla, instala el listener del filtro, desactiva Editar/Eliminar sin selección y llama a `cargar()`.

## 11.6. ObservableList y filtro vivo

- `items = FXCollections.observableArrayList()` contiene las reservas cargadas.
- `filtrados = new FilteredList<>(items, r -> true)` envuelve la colección.
- `tabla.setItems(filtrados)` enlaza el resultado a JavaFX.
- `filtro.textProperty().addListener(...)` recalcula el predicado mientras se escribe.

Para huésped, documento y código se usa búsqueda por subcadena ignorando mayúsculas/minúsculas. Para el piso se compara el texto con el número del piso. **El filtro es en memoria sobre el listado recuperado, no una consulta SQL ejecutada por cada tecla.**

## 11.7. Ventana modal y transferencia de datos

`MainController.abrirFormulario(Reserva original)` carga el FXML secundario, recupera su controlador con `loader.getController()` y ejecuta `controller.preparar(original, repository)`.

- Si `original == null`, se trata de una nueva inscripción.
- Si hay `original`, se precargan nombre, documento, habitación y fechas.
- `showAndWait()` mantiene el flujo hasta que el usuario cierre la ventana.
- `controller.guardado()` informa a la principal si hubo un guardado correcto; de ser así, `cargar()` consulta nuevamente MySQL.

**Diferencia importante:** al utilizar una referencia al mismo `HotelRepository`, el formulario secundario puede operar sobre las mismas interfaces DAO sin escribir SQL ni manejar una conexión propia.

## 11.8. Cálculo interactivo

`FormController.calcular()` reacciona a cambios en habitación, entrada y salida. Si las fechas son válidas, calcula las noches y actualiza la etiqueta `precio`; si no, muestra un mensaje solicitando fechas válidas.

## 11.9. Errores de entrada

`FormController.guardar()` intenta construir `Reserva`. Ante `IllegalArgumentException` o `PersistenciaException`, coloca el mensaje en la etiqueta `error` sin cerrar el formulario. Si se guarda, cierra la ventana.

## 11.10. MVC

| Componente | Archivo principal | Qué hace | Qué no debería hacer |
|---|---|---|---|
| Modelo | `Reserva`, `Habitacion`, subtipos | Regla, tarifa, validación | Dibujar controles o conectarse a BD |
| Vista | `MainView.fxml`, `ReservaForm.fxml` | Disposición de controles | Ejecutar SQL |
| Controlador | `MainController`, `FormController` | Reaccionar al usuario y actualizar la vista | Contener credenciales ni SQL |
| Repository | `HotelRepository` | Coordinar acceso a datos para controladores | Manejar controles gráficos |
| DAO | `JdbcReservaDAO`, `JdbcHabitacionDAO` | Consultar, transformar y persistir datos | Conocer botones y escenas |

## 11.11. Recomendaciones para capturas de EA2

1. Pantalla principal con tabla cargada.
2. Buscar por documento con resultado filtrado.
3. Formulario al crear inscripción.
4. Formulario al editar inscripción con datos transferidos.
5. Mensaje de validación tras una fecha incorrecta.
6. Tarifa estimada para tipos diferentes.

Evitar mostrar datos personales auténticos en las capturas.

---

# 12. EA3: base de datos, MER y persistencia

## 12.1. Diseño relacional real

La base se denomina **`hotelmanager`** y contiene exactamente tres tablas en el script revisado:

1. `pisos`.
2. `habitaciones`.
3. `reservas`.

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

## 12.2. Diccionario de datos: `pisos`

| Campo | Tipo | Restricción | Propósito |
|---|---|---|---|
| `id` | `BIGINT UNSIGNED` | PK, AUTO_INCREMENT | Identificador único. |
| `numero` | `INT` | UNIQUE, CHECK > 0 | Piso físico del hotel. |

Un piso puede tener varias habitaciones, pero cada habitación pertenece a un piso.

## 12.3. Diccionario de datos: `habitaciones`

| Campo | Tipo | Restricción | Propósito |
|---|---|---|---|
| `id` | `BIGINT UNSIGNED` | PK, AUTO_INCREMENT | Identificador. |
| `codigo` | `VARCHAR(20)` | UNIQUE, NOT NULL | Código comercial de habitación. |
| `numero` | `INT` | CHECK > 0 | Número en el edificio. |
| `piso_id` | `BIGINT UNSIGNED` | FK a `pisos.id` | Relación con piso. |
| `capacidad` | `INT` | CHECK > 0 | Capacidad nominal. |
| `tipo` | `ENUM` | ESTANDAR / SUPERIOR / SUITE | Discriminador de subtipo. |
| `caracteristica` | `BOOLEAN` | NOT NULL | Indicador que depende del tipo. |

**Restricción compuesta:** `UNIQUE(piso_id, numero)` evita dos habitaciones con el mismo número dentro de un mismo piso.

**Diseño deliberadamente acotado:** `caracteristica` es un solo booleano interpretado como aire acondicionado, vista al mar o jacuzzi según `tipo`; no hay tres tablas específicas. Es una simplificación del MER para el examen. No afirmarlo como un modelo flexible de equipamientos de producción.

## 12.4. Diccionario de datos: `reservas`

| Campo | Tipo | Restricción | Propósito |
|---|---|---|---|
| `id` | `BIGINT UNSIGNED` | PK, AUTO_INCREMENT | ID de inscripción. |
| `huesped` | `VARCHAR(120)` | NOT NULL | Nombre escrito al registrar. |
| `documento` | `VARCHAR(30)` | NOT NULL | Documento/RUT como texto. |
| `habitacion_id` | `BIGINT UNSIGNED` | FK | Habitación seleccionada. |
| `fecha_entrada` | `DATE` | NOT NULL | Inicio. |
| `fecha_salida` | `DATE` | CHECK > entrada | Fin de noches reservadas. |

Índices: `idx_reservas_habitacion_fechas` y `idx_reservas_documento`. La integridad referencial utiliza `ON DELETE RESTRICT` para impedir eliminar una habitación que posee reservas asociadas.

## 12.5. Normalización hasta 3FN: explicación defendible

- **1FN:** cada campo almacena un valor simple; no hay listas de reservas dentro de una habitación.
- **2FN:** las tablas tienen PK simple y los atributos dependen de ella.
- **3FN:** los datos del piso están en `pisos` y no se duplican en cada reserva; las reservas almacenan FK de la habitación y no repiten su piso, capacidad o tarifa.

**Matiz:** el nombre y documento del huésped se repiten potencialmente entre reservas porque no hay entidad `huespedes` independiente. La 3FN local de las tablas no garantiza ausencia de toda repetición semántica en el dominio. Para escalar el producto, convendría normalizar huéspedes como una cuarta entidad. La tarifa calculada tampoco queda como columna guardada; esto evita duplicación, pero significa que cambios futuros de reglas podrían alterar el total mostrado de reservas antiguas.

## 12.6. Datos semilla

El SQL crea 3 pisos: 1, 3 y 5. Inserta 6 habitaciones:

| Código | Número | Piso | Capacidad | Tipo | Característica | Tarifa |
|---|---:|---:|---:|---|---|---:|
| HAB-E101 | 101 | 1 | 2 | ESTANDAR | Aire sí | $49.500 |
| HAB-E102 | 102 | 1 | 2 | ESTANDAR | Aire no | $45.000 |
| HAB-S301 | 301 | 3 | 3 | SUPERIOR | Mar sí | $86.250 |
| HAB-S302 | 302 | 3 | 2 | SUPERIOR | Mar no | $75.000 |
| HAB-L501 | 501 | 5 | 4 | SUITE | Jacuzzi sí | $180.000 |
| HAB-L502 | 502 | 5 | 3 | SUITE | Jacuzzi no | $150.000 |

**No se crean reservas semilla**, porque el flujo evaluable debe registrar datos desde JavaFX.

## 12.7. Configuración centralizada de JDBC

`ConexionBD.abrir()` obtiene los valores desde variables de entorno (si existen) o utiliza valores de desarrollo por defecto:

```text
HOTEL_DB_URL      jdbc:mysql://127.0.0.1:3306/hotelmanager?useSSL=false&serverTimezone=America/Santiago
HOTEL_DB_USER     root
HOTEL_DB_PASSWORD [vacío]
```

La conexión se crea mediante `DriverManager.getConnection(url, usuario, clave)`.

**Seguridad:** estos valores por defecto ayudan a probar XAMPP, pero `root` sin contraseña y `useSSL=false` no son configuraciones recomendables para producción. Mantener credenciales reales fuera de Git; para una instalación real crear usuario con privilegios mínimos.

## 12.8. Driver Maven

El `pom.xml` incluye `com.mysql:mysql-connector-j:8.4.0`, que proporciona el controlador JDBC necesario. También declara OpenJFX, JUnit y los plugins de compilación, pruebas y JavaFX.

## 12.9. Contratos DAO

`HabitacionDAO` define `obtenerTodas()`.

`ReservaDAO` define:

```java
List<Reserva> obtenerTodas();
Reserva insertar(Reserva reserva);
void actualizar(Reserva reserva);
void eliminar(long id);
```

Estas interfaces describen **qué operaciones existen**, sin imponer cómo se guardan los datos.

## 12.10. Implementaciones concretas

- `JdbcHabitacionDAO.obtenerTodas()`: realiza `SELECT` con `JOIN pisos`, recorre filas y construye `Estandar`, `Superior` o `Suite` según `tipo`.
- `JdbcReservaDAO.obtenerTodas()`: usa `JOIN` entre reservas, habitaciones y pisos, transforma cada fila en `Reserva`.
- `JdbcReservaDAO.insertar()`: valida disponibilidad, inserta con parámetros y obtiene ID generado.
- `JdbcReservaDAO.actualizar()`: comprueba disponibilidad excluyendo el ID actual y actualiza campos.
- `JdbcReservaDAO.eliminar()`: borra por ID y verifica filas afectadas.

## 12.11. Qué hace Repository

`HotelRepository` recibe `HabitacionDAO` y `ReservaDAO` mediante su constructor. Expone métodos que usa la interfaz:

```java
obtenerHabitaciones()
obtenerInscripciones()
registrar(Reserva r)
actualizar(Reserva r)
eliminar(long id)
```

Esta clase **no contiene SQL**. Su aporte es centralizar la puerta de entrada a datos y evitar que el controlador dependa directamente de cada consulta JDBC.

## 12.12. PreparedStatement

Ejemplo representativo y fiel a la consulta de inserción:

```java
String sql = "INSERT INTO reservas(huesped,documento,habitacion_id,fecha_entrada,fecha_salida) "
           + "VALUES (?,?,?,?,?)";
try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
    ps.setString(1, r.getHuesped());
    ps.setString(2, r.getDocumento());
    ps.setLong(3, r.getHabitacion().getId());
    ps.setDate(4, java.sql.Date.valueOf(r.getEntrada()));
    ps.setDate(5, java.sql.Date.valueOf(r.getSalida()));
    if (ps.executeUpdate() != 1) throw new SQLException("No se insertó la inscripción.");
}
```

Los signos `?` se reemplazan con valores tipados. Esto evita concatenar directamente la entrada del usuario al SQL y reduce riesgos de inyección SQL.

## 12.13. Recursos de JDBC

El código emplea `try-with-resources` para conexiones, `PreparedStatement` y `ResultSet`. Con ello los objetos se cierran al finalizar cada operación, incluso si ocurre una excepción. Al usar transacciones se realiza `commit()` ante éxito y `rollback()` cuando ocurre una excepción durante la escritura.

## 12.14. Identificadores autogenerados

`INSERT` utiliza `Statement.RETURN_GENERATED_KEYS`. El resultado se recupera con `getGeneratedKeys()` y se devuelve como una nueva instancia mediante `Reserva.conId(...)`.

## 12.15. Comprobación de filas afectadas

En inserción, actualización y eliminación se verifica que `executeUpdate()` afecte una fila. Si no existe la reserva a editar/eliminar, se informa en lugar de fingir que la operación se completó.

## 12.16. Consultas SQL útiles para demostrar

```sql
USE hotelmanager;
SELECT * FROM pisos ORDER BY numero;
SELECT * FROM habitaciones ORDER BY piso_id, numero;
SELECT * FROM reservas ORDER BY fecha_entrada DESC, id DESC;

SELECT r.id,
       r.huesped,
       r.documento,
       h.codigo AS habitacion,
       p.numero AS piso,
       r.fecha_entrada,
       r.fecha_salida
FROM reservas AS r
JOIN habitaciones AS h ON h.id = r.habitacion_id
JOIN pisos AS p ON p.id = h.piso_id
ORDER BY r.id DESC;
```

## 12.17. Consulta de conflicto por fechas

```sql
SELECT COUNT(*)
FROM reservas
WHERE habitacion_id = ?
  AND fecha_entrada < ?
  AND fecha_salida > ?
  AND id <> ?;
```

El segundo parámetro recibe la **nueva salida**, el tercero la **nueva entrada**, y el cuarto el ID a excluir cuando se edita. Esta consulta se ejecuta **dentro de una transacción**, después de bloquear la fila de habitación con `SELECT id ... FOR UPDATE`.

---

# 13. Recorridos completos CRUD

## 13.1. Crear (CREATE)

1. `MainView.fxml` dispara `#nueva`.
2. `MainController.nueva()` llama `abrirFormulario(null)`.
3. Se carga `ReservaForm.fxml` y se llama a `FormController.preparar(...)`.
4. El usuario completa el formulario.
5. `FormController.guardar()` construye `Reserva`, validando campos y fechas.
6. Se invoca `repository.registrar(r)`.
7. `HotelRepository` delega a `ReservaDAO.insertar()`.
8. `JdbcReservaDAO` abre conexión y comienza transacción.
9. Se bloquea la habitación y comprueban conflictos; si no hay, se ejecuta INSERT parametrizado.
10. Recupera ID, realiza COMMIT y devuelve la reserva.
11. Se marca `guardado=true`, se cierra el formulario y la principal vuelve a consultar datos.

## 13.2. Leer (READ)

`MainController.cargar()` → `repository.obtenerInscripciones()` → `ReservaDAO.obtenerTodas()` → SELECT/JOIN → `Reserva` por fila → `items.setAll(...)` → `FilteredList` → `TableView`.

## 13.3. Actualizar (UPDATE)

1. Seleccionar fila y pulsar Editar.
2. Se envía la `Reserva original` al formulario.
3. Se precargan todos los campos.
4. Se construye nueva Reserva con **el ID original**.
5. `repository.actualizar()` llama al DAO.
6. Se comprueba disponibilidad excluyendo su propio registro.
7. Se actualiza por `WHERE id=?`.
8. Tras COMMIT, tabla se recarga.

## 13.4. Eliminar (DELETE)

1. Seleccionar inscripción.
2. Pulsar Eliminar.
3. Confirmar mediante `Alert`.
4. `repository.eliminar(id)` delega a DAO.
5. Se ejecuta `DELETE FROM reservas WHERE id=?`.
6. Se verifica una fila afectada y se recarga la tabla.

## 13.5. Errores

El flujo no debe mostrar éxito si la escritura ha fallado. Si las fechas no son válidas, el constructor de `Reserva` lanza una excepción; si ocurre un conflicto de habitación, el DAO lanza `PersistenciaException`; ambos mensajes pueden mostrarse en el formulario.

---

# 14. Validación, integridad, seguridad y limitaciones

## 14.1. Protecciones presentes

| Protección | Capa | Estado |
|---|---|---|
| Nombre obligatorio | Modelo | Sí |
| Documento obligatorio | Modelo | Sí, no formato |
| Fechas presentes y coherentes | Modelo y CHECK SQL | Sí |
| Habitación existente | FK / consulta transaccional | Sí |
| No superposición en una habitación | DAO | Sí, al guardar/editar |
| Parametrización SQL | DAO | Sí |
| Claves primarias y foráneas | SQL | Sí |
| Código de habitación único | SQL | Sí |
| Número de habitación único por piso | SQL | Sí |
| Confirmación de eliminación | Vista/controlador | Sí |
| Rollback en operaciones transaccionales | DAO | Sí |
| ID generado automáticamente | SQL/DAO | Sí |

## 14.2. Seguridad que NO debe prometerse

- No hay autenticación, roles o autorización por usuario.
- No hay cifrado de información personal en reposo.
- No existe bitácora de auditoría de operadores.
- No se valida el algoritmo del dígito verificador del RUT.
- No se impide que el mismo documento tenga dos reservas simultáneas en habitaciones diferentes.
- No se valida que una fecha sea futura.
- No se consulta disponibilidad antes de que el usuario presione Guardar.
- No hay gestión de pagos ni resguardo de datos de tarjetas.
- No hay infraestructura de respaldo, recuperación ni pruebas de carga documentadas.

## 14.3. Concurrencia: alcance preciso

El bloqueo `SELECT ... FOR UPDATE` sobre la habitación busca serializar escrituras concurrentes para el mismo recurso. Se complementa con comprobación de intervalos y transacciones. Es una protección importante, pero no reemplaza pruebas de concurrencia real y configuración apropiada de aislamiento/transacciones del motor elegido. En una defensa es correcto decir: **«Implementamos un control transaccional de disponibilidad y queda pendiente validarlo bajo múltiples procesos concurrentes»**, salvo que presenten evidencia de pruebas reales.

## 14.4. Otros riesgos técnicos

- **Tarifa histórica:** el importe no se persiste en reserva; se recalcula según el código vigente. Si cambian precios, los importes históricos podrían variar.
- **Disponibilidad anticipada:** el ComboBox muestra el catálogo completo, no las habitaciones libres filtradas por fechas.
- **Datos del huésped:** se guardan directamente en reserva; una tabla de huéspedes sería mejor para una versión mayor.
- **Privacidad:** para el PPT se deben inventar nombres/documentos o usar datos ficticios no atribuibles a personas reales.
- **Credenciales:** la configuración `root` sin clave es solo de laboratorio local.

## 14.5. Mejoras propuestas (NO declararlas implementadas)

1. Validación de RUT con módulo 11 y soporte de otros documentos.
2. Catálogo de huéspedes con identificación normalizada y alertas de duplicidad.
3. Disponibilidad en tiempo real según entrada/salida.
4. Snapshot de tarifa/noche y total acordado en cada reserva.
5. Estado de reserva: pendiente, confirmada, cancelada, alojada, finalizada.
6. Login, perfiles y auditoría de cambios.
7. Pruebas de concurrencia automatizadas con dos conexiones.
8. Respaldo y restauración de datos.

---

# 15. Datos y escenarios para demostración

## 15.1. Dataset de habitaciones

Utilizar las seis habitaciones provistas por `hotelmanager.sql`, indicadas en la sección 12.6. No hace falta inventar otros tipos.

## 15.2. Caso A: inscripción nueva

- Nombre ficticio: **Camila Fuentes**.
- Documento ficticio ilustrativo: **DOC-DEMO-001** (el código acepta texto; no presume RUT válido).
- Habitación: **HAB-E101** (Estándar con aire).
- Entrada: **05/01/2027**.
- Salida: **07/01/2027**.
- Noches: **2**.
- Total: **$99.000**.

## 15.3. Caso B: edición

Cambiar la habitación del caso A a **HAB-S301** (Superior con vista), sin modificar las fechas.

- Noches: 2.
- Precio por noche: $86.250.
- Nuevo total: **$172.500**.
- Se espera conservar el ID de inscripción.

## 15.4. Caso C: conflicto

Crear otra inscripción en **HAB-S301**, entrada 06/01/2027, salida 08/01/2027.

- Se solapa con la reserva del caso B.
- Se espera mensaje de rechazo.
- Consultar MySQL y verificar que no apareció una fila nueva por ese intento.

## 15.5. Caso D: mismo huésped, otra habitación

Si se usa el mismo documento en HAB-E102 y fechas iguales, el código **no incluye una prohibición por documento**. Este caso permite explicar honestamente el alcance del control: se impiden conflictos de **habitación**, no duplicados globales de **huésped**.

## 15.6. Caso E: entrada y salida el mismo día

El constructor de `Reserva` debe rechazar la operación porque el tiempo contratado sería cero noches.

## 15.7. Caso F: eliminación

Eliminar la reserva del caso B, confirmar, volver a buscar y comprobar que desapareció; consultar tabla `reservas` en MySQL.

---

# 16. Plan de pruebas y evidencias

**Importante:** la columna de resultado siguiente indica **resultado esperado**, no certifica que la prueba se haya ejecutado. Registrar el resultado real y capturas antes de entregar.

| ID | Prueba | Procedimiento | Resultado esperado | Resultado real |
|---|---|---|---|---|
| P-01 | Arranque | MySQL activo; ejecutar `Launcher` | Ventana principal abre sin excepción | [PENDIENTE] |
| P-02 | Catálogo | Abrir nueva inscripción | Se ven 6 habitaciones | [PENDIENTE] |
| P-03 | CREATE | Ingresar caso A y guardar | Aparece fila, $99.000 | [PENDIENTE] |
| P-04 | READ | Reiniciar aplicación | Fila del caso A persiste | [PENDIENTE] |
| P-05 | Buscar huésped | Escribir Camila | Solo coincidencias visibles | [PENDIENTE] |
| P-06 | Buscar documento | Escribir DOC-DEMO-001 | Encuentra inscripción | [PENDIENTE] |
| P-07 | UPDATE | Cambiar a HAB-S301 | Total $172.500 y mismo ID | [PENDIENTE] |
| P-08 | Persistencia edición | Reiniciar | Se mantiene HAB-S301 | [PENDIENTE] |
| P-09 | Conflicto | Intentar caso C | Error, no INSERT | [PENDIENTE] |
| P-10 | Fechas inválidas | Entrada=salida | Mensaje, no guardar | [PENDIENTE] |
| P-11 | Huésped vacío | Vaciar nombre | Mensaje, no guardar | [PENDIENTE] |
| P-12 | Documento vacío | Vaciar documento | Mensaje, no guardar | [PENDIENTE] |
| P-13 | DELETE | Eliminar caso B | Desaparece de BD | [PENDIENTE] |
| P-14 | MySQL apagado | Detener motor y cargar | Mensaje dentro de ventana | [PENDIENTE] |
| P-15 | Tarifas | Probar 3 subtipos | 49500, 86250, 180000 con extra | [PENDIENTE] |
| P-16 | JUnit | Ejecutar `mvn test` | Tests de modelo pasan | [PENDIENTE] |
| P-17 | Concurrencia | Dos sesiones con mismo intervalo | No doble reserva en resultado | [NO VERIFICADA] |

## 16.1. JUnit incluido en el proyecto

`ModeloTest.java` declara tres pruebas:

1. `tarifaPolimorfica()`.
2. `validacionesReserva()`.
3. `colaboracionEntreObjetos()`.

Estas prueban reglas de modelo. **No sustituyen pruebas integradas de JavaFX y MySQL**. El equipo debe ejecutarlas realmente antes de afirmar que pasaron.

## 16.2. Evidencias para guardar

- Captura de tabla de habitaciones/pisos en phpMyAdmin.
- Captura de `MainView` con inscripciones.
- Captura de formulario durante edición.
- Captura de filtro.
- Captura de validación.
- Captura de resultado tras reinicio.
- Captura de error por conexión fallida.
- Salida de Maven Tests sin fallas.
- Historial Git con commits de ambos.

## 16.3. Formato de registro

```text
Prueba: P-07 Editar inscripción
Fecha:
Responsable:
Datos utilizados:
Resultado esperado:
Resultado observado:
Estado: APROBADA / FALLIDA / NO EJECUTADA
Evidencia: docs/evidencias/<archivo>.png
Acción correctiva:
```

---

# 17. Instalación, ejecución y diagnóstico

## 17.1. Requisitos locales

- Windows con IntelliJ IDEA.
- **JDK 21**, recomendado por la configuración Maven.
- Maven integrado o instalado.
- XAMPP con servicio MySQL/MariaDB compatible y phpMyAdmin.
- Dependencias Maven disponibles (puede requerir Internet en la primera descarga).

## 17.2. Preparar BD

1. Abrir XAMPP e iniciar el módulo MySQL.
2. Abrir phpMyAdmin.
3. Importar **`hotelmanager.sql`** desde la raíz del proyecto.
4. Verificar tablas `pisos`, `habitaciones`, `reservas`.
5. Comprobar 3 pisos y 6 habitaciones.

## 17.3. Preparar IntelliJ

1. Abrir la carpeta que contiene `pom.xml`.
2. Importar/recargar proyecto Maven.
3. Establecer SDK/JDK 21 y nivel de lenguaje adecuado.
4. Esperar a que Maven resuelva JavaFX y MySQL Connector/J.
5. Verificar valores de `ConexionBD` o variables de entorno.
6. Ejecutar `cl.edu.hotelmanager.Launcher` (método `main`).

Alternativa Maven (terminal en raíz):

```bash
mvn clean test
mvn javafx:run
```

## 17.4. Problema FXML resuelto en copia corregida

Hubo un problema con `columnResizePolicy="CONSTRAINED_RESIZE_POLICY"` al cargar `MainView.fxml`. En el proyecto corregido se retiró la atribución textual del FXML y se configuró en `MainController.initialize()`:

```java
tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
```

Esto evita el error `Unable to coerce CONSTRAINED_RESIZE_POLICY to interface javafx.util.Callback`.

## 17.5. Tamaño del formulario

El tamaño de la ventana secundaria se fija al construir `new Scene(root, ancho, alto)` en `MainController.abrirFormulario()`, no en `App.start()`. El usuario ajustó localmente a **610 × 650** para evitar que los botones inferiores quedaran cortados. Verificar el archivo efectivamente entregado antes de capturar o comprimir.

## 17.6. Advertencia Java 25

En el entorno del usuario apareció un aviso sobre `System::load` y acceso nativo con JavaFX 21. Ese warning no fue la causa del fallo FXML reportado. Se recomienda JDK 21 por concordancia con el `pom.xml`. No cambiar versiones solo para ocultar un warning sin probar compatibilidad.

## 17.7. Diagnóstico rápido

| Síntoma | Revisar |
|---|---|
| No hay ventana | Clase `Launcher`, JDK, FXML, CSS, stacktrace. |
| `LoadException` | Línea indicada de FXML y atributos no compatibles. |
| No conecta MySQL | Servicio XAMPP, host, puerto, base, usuario y clave. |
| Tabla vacía | `SELECT * FROM reservas`; la base nueva no incluye reservas semilla. |
| Formulario cortado | Tamaño de `Scene` en `MainController.abrirFormulario()`. |
| No guarda | Mensaje en `error`, conflicto de fechas, FK y conexión. |
| Maven no resuelve | JDK, repositorios, conexión de descarga y recarga Maven. |
| Clave incorrecta | Variables `HOTEL_DB_USER` y `HOTEL_DB_PASSWORD`. |

---

# 18. Git y trabajo colaborativo

## 18.1. Lo que deben demostrar

El documento del examen pide **repositorio público desde el inicio**, commits de ambos integrantes desde sus propias cuentas, al menos una rama de desarrollo fusionada y, para máximo logro grupal del indicador Git, al menos diez commits distribuidos durante el trabajo.

## 18.2. Propuesta de organización del equipo

**Distribución sugerida, no historial ya realizado:**

- Integrante A: revisar EA1, reglas del modelo, pruebas unitarias, MER y SQL.
- Integrante B: revisar EA2, FXML, eventos, filtros y formulario.
- Ambos: EA3, pruebas de persistencia, integración, capturas y defensa cruzada.

No es conveniente que solo uno entienda la BD y el otro solo JavaFX: ambos podrían recibir preguntas sobre todas las capas.

## 18.3. Rama de desarrollo y fusión (comandos orientativos)

```bash
git status
git switch -c feature/validaciones-formulario
# editar realmente los archivos de la funcionalidad
git add src/main/java/cl/edu/hotelmanager/ui/
git commit -m "Mejorar validaciones del formulario de estadias"
git switch main
git merge feature/validaciones-formulario
```

**No ejecutar comandos para fabricar commits ficticios**: el historial debe representar aportes reales de cada estudiante.

## 18.4. Ejemplos de mensajes de commit (solo como referencia)

1. Definir clases de dominio para habitaciones y estadías.
2. Agregar validaciones de huéspedes y fechas.
3. Implementar tarifas por subtipo.
4. Diseñar vistas FXML y estilo.
5. Enlazar eventos al controlador principal.
6. Incorporar formulario secundario.
7. Diseñar MER y script SQL.
8. Implementar conexión y consultas JDBC.
9. Integrar Repository con DAO.
10. Agregar pruebas, documentación y correcciones.

Los mensajes deben reflejar cambios **efectivamente realizados**, no una distribución retroactiva artificial.

## 18.5. `.gitignore`

Excluir `target/`, carpetas de IDE no compartibles, temporales, contraseñas y dependencias descargadas. **No excluir `.git/` del ZIP de entrega**, porque el examen exige poder revisar el historial.

## 18.6. Verificaciones antes de AVA

```bash
git status
git log --oneline --graph --decorate --all
git branch -a
```

Comprobar que la URL pública funcione sin iniciar sesión, que los commits sean atribuibles a ambos y que el ZIP incluya `.git` y el MER. Si el repositorio no está publicado todavía, escribir «pendiente», no inventar URL.

---

# 19. PPT: contenido completo de las siete láminas

> **Regla para la PPT:** poner conceptos y evidencias, no pegar párrafos del informe en las diapositivas. El examen indica explicar con palabras propias y sin leer diapositivas o notas. El guion siguiente es material para **ensayar**, no para leer durante la defensa.

## LÁMINA 1 — Caso y objetivo (0:45)

**Título:** HotelManager — Inscripciones de estadías.

**En pantalla:** nombre del proyecto, integrantes, asignatura, usuario objetivo, problema en una frase. Imagen recomendada: captura real de la ventana principal o imagen propia relacionada con hotelería.

**Idea central:** «Diseñamos una herramienta para recepción que registra huéspedes, habitaciones y fechas, calcula el total de una estadía y conserva los datos en MySQL».

**Qué explicar:** usuario, problema, objetivo y por qué no basta con un listado manual.

**Evidencia:** captura principal y título de la aplicación.

## LÁMINA 2 — Alcance y requerimientos (1:15)

**En pantalla:** cuatro operaciones CRUD; datos principales; una regla de validación; lo que queda fuera del alcance.

**Contenido listo para transformar en viñetas:**

- Registro: huésped, documento, habitación, fecha de entrada y salida.
- Consulta: tabla con búsqueda por huésped/documento/habitación/piso.
- Edición: actualización de inscripción existente.
- Eliminación: confirmación del usuario.
- Reglas: fechas coherentes, habitación sin reservas solapadas y tarifa polimórfica.
- Exclusiones: pagos, facturación y administración de catálogo desde UI.

**Qué explicar:** mostrar un ejemplo de habitación y fechas que provoque rechazo.

**Evidencia:** captura de formulario y ejemplo de mensaje.

## LÁMINA 3 — EA1: POO (2:00)

**En pantalla:** diagrama de clases de la sección 10.1, tres tarifas, relación `Reserva → Habitacion → Piso`.

**Mensajes clave:**

- `Habitacion` abstracta reúne atributos comunes.
- `Estandar`, `Superior`, `Suite` heredan y redefinen tarifa.
- `Tarificable` establece contrato y ofrece cálculo total.
- `calcularTotal(...)` demuestra sobrecarga.
- `Reserva` relaciona huésped, habitación y fechas.
- Constructores validan, colecciones tipadas gestionan objetos.

**Demostración de polimorfismo:** para una noche, Estandar con aire = $49.500, Superior con vista = $86.250 y Suite con jacuzzi = $180.000.

**Explicación corta para practicar:** «Aunque se invoque el mismo método sobre una referencia de tipo Habitacion, se ejecuta la versión correspondiente al subtipo real».

**Archivos a mostrar:** `Habitacion.java`, `Tarificable.java`, `Estandar.java`, `Superior.java`, `Suite.java`, `Reserva.java`.

## LÁMINA 4 — EA2: JavaFX/MVC (2:00)

**En pantalla:** dos capturas reales lado a lado, flechas `FXML → Controller → Repository`.

**Contenido:**

- Vista principal para consultar y filtrar.
- Ventana modal para registrar o editar.
- `fx:id`, `fx:controller` y `@FXML` enlazan FXML con eventos.
- `ObservableList` y `FilteredList` actualizan la tabla.
- Fechas y habitación recalculan la tarifa.
- El controlador valida y muestra mensajes.

**Recorrido a explicar:** pulsar Nueva inscripción → cargar FXML → `FormController.preparar()` → Guardar → volver a tabla.

**Archivos:** `MainView.fxml`, `ReservaForm.fxml`, `MainController.java`, `FormController.java`, `App.java`, `Launcher.java`.

## LÁMINA 5 — EA3: BD, Repository y DAO (2:00)

**En pantalla:** MER de la sección 12, claves PK/FK destacadas, flechas `Controller → HotelRepository → ReservaDAO → JdbcReservaDAO → MySQL`.

**Contenido:**

- 3 tablas y relaciones 1:N.
- MySQL como persistencia definitiva.
- JDBC con conexión en `ConexionBD`.
- Interfaces DAO desacoplan el acceso.
- Repository centraliza operaciones del controlador.
- `PreparedStatement` parametriza consultas.
- Transacción y comprobación de conflictos de fechas.

**Explicación corta para practicar:** «Al guardar, el controlador valida, Repository delega al DAO, JDBC ejecuta la consulta parametrizada, la base confirma la operación y el controlador vuelve a cargar la tabla».

**Archivos:** `hotelmanager.sql`, `ConexionBD.java`, `ReservaDAO.java`, `JdbcReservaDAO.java`, `HotelRepository.java`.

## LÁMINA 6 — Demostración en vivo (3:00)

**Presentar una secuencia limpia y ensayada:**

1. Abrir aplicación conectada a MySQL.
2. Crear caso A; mostrar cálculo de $99.000 y guardar.
3. Buscar «Camila» en la tabla.
4. Editar a HAB-S301; mostrar $172.500.
5. Mostrar una entrada/salida inválida y explicar que no se guarda.
6. Cerrar/reabrir (si el tiempo alcanza) y mostrar persistencia.
7. Eliminar y revisar la tabla; dejar SELECT listo en phpMyAdmin como respaldo.

**Plan B por tiempo:** enseñar capturas reales de la misma secuencia y una consulta SQL, sin afirmar que la demo live ocurrió si no se realizó.

## LÁMINA 7 — Git y cierre (1:00)

**En pantalla:** URL pública real, esquema de ramas, contribuciones auténticas de ambos, capturas de commits/merge.

**Qué explicar:** qué se hizo en la rama, cómo se probó, cómo se fusionó, qué contiene `.gitignore`, cómo recuperar el proyecto desde Git y qué problema concreto resuelve.

**Conclusión corta sugerida:** «HotelManager integra diseño orientado a objetos, una interfaz de escritorio y persistencia relacional en un flujo de inscripción de estadías verificable».

## 19.1. Resumen del tiempo

| Lámina | Tiempo |
|---|---:|
| 1. Caso y objetivo | 0:45 |
| 2. Alcance | 1:15 |
| 3. EA1 | 2:00 |
| 4. EA2 | 2:00 |
| 5. EA3 | 2:00 |
| 6. Demo | 3:00 |
| 7. Git y cierre | 1:00 |
| **Ensayo planificado** | **12:00** |
| **Margen hasta 15 min** | **3:00** |

## 19.2. Indicaciones prácticas para quien diseñe el PPT

- Usar una paleta coherente con el CSS del proyecto, evitando demasiados colores.
- Incluir **capturas reales** de la aplicación y no maquetas como si fueran resultados ejecutados.
- Una lámina técnica debe tener un diagrama legible, no código completo pegado.
- Destacar una sola conclusión por diapositiva.
- Escribir los nombres de clases tal como aparecen en Java.
- Usar el MER auténtico de tres tablas; no agregar una tabla de huéspedes inexistente.
- Comprobar que las tarifas coincidan con el código.
- Cuidar datos ficticios en capturas.

---

# 20. Defensa: banco de preguntas y respuestas

## EA1 — POO

**1. ¿Qué problema resuelve el programa?** Centraliza inscripciones de estadías y permite consultar, modificar y eliminar registros persistidos.

**2. ¿Qué es un objeto?** Una instancia de una clase con datos y comportamiento; por ejemplo, una `Suite` concreta con código, capacidad y cálculo de tarifa.

**3. ¿Qué es encapsulamiento?** Mantener atributos privados y exponer acceso controlado mediante métodos; en `Reserva`, el constructor impide fechas inconsistentes.

**4. ¿Para qué sirve una clase abstracta?** Centraliza características compartidas de un concepto que no debe instanciarse de forma genérica. `Habitacion` es abstracta.

**5. ¿Qué es herencia aquí?** `Estandar`, `Superior` y `Suite` reutilizan atributos y estructura de `Habitacion`.

**6. ¿Qué es polimorfismo?** La misma llamada `calcularTarifaNoche()` produce resultados distintos según el subtipo real.

**7. ¿Qué es una interfaz?** Un contrato de operaciones; `Tarificable` declara el método de tarifa y ofrece métodos predeterminados de total.

**8. ¿Diferencia entre interfaz y clase abstracta?** La interfaz expresa comportamiento exigido; la clase abstracta puede poseer estado, constructor y atributos compartidos.

**9. ¿Qué es sobrecarga?** Dos firmas del mismo método: `calcularTotal(noches)` y `calcularTotal(noches, descuento)`.

**10. ¿Qué es sobrescritura?** Redefinición de un método heredado; las clases concretas implementan su tarifa con `@Override`.

**11. ¿Qué objetos colaboran?** `Reserva` referencia `Habitacion`, y esta referencia `Piso`.

**12. ¿Qué colección tipada usan?** `List<Reserva>` en acceso a datos y `ObservableList<Reserva>` en UI.

**13. ¿Dónde hay un ciclo?** `while (rs.next())` al transformar filas SQL en objetos Java.

**14. ¿Dónde hay condición?** En las validaciones de fecha y las tarifas de cada tipo.

**15. ¿Qué excepción se utiliza para entrada incorrecta?** `IllegalArgumentException` en constructores y cálculo.

**16. ¿Por qué se utiliza `LocalDate`?** Representa una fecha sin hora, suficiente para estadías contadas por noches.

**17. ¿Por qué la tarifa no se escribe directamente en el controlador?** Porque es una regla del modelo y debe ejecutarse igual desde cualquier interfaz.

**18. ¿Qué ventaja tiene `conId()`?** Crea una copia con el ID que generó MySQL después de insertar.

## EA2 — JavaFX/MVC

**19. ¿Qué es MVC?** Modelo = datos/reglas; Vista = FXML; Controlador = eventos/coordinación.

**20. ¿Qué es FXML?** Marcado declarativo con el que se construye la interfaz JavaFX.

**21. ¿Qué es `fx:controller`?** Enlaza el FXML con la clase controladora.

**22. ¿Qué es `fx:id`?** Identificador que permite inyectar el control en un atributo `@FXML`.

**23. ¿Qué hace `@FXML`?** Señala miembros y métodos accesibles para FXMLLoader.

**24. ¿Qué hace `initialize()`?** Configura columnas, tabla, filtro, controles y primera carga.

**25. ¿Para qué sirve `TableView`?** Para mostrar y seleccionar filas de objetos del modelo.

**26. ¿Por qué `ObservableList`?** Permite reflejar cambios de colección en componentes JavaFX.

**27. ¿Cómo funciona la búsqueda sin botón?** Un listener del campo de texto ajusta el predicado de `FilteredList` mientras se escribe.

**28. ¿Es SQL en tiempo real por cada tecla?** No; filtra en memoria los registros previamente cargados.

**29. ¿Cómo se abre el formulario?** `FXMLLoader`, `Parent`, `Scene`, `Stage` modal y `showAndWait()`.

**30. ¿Cómo se traspasa la reserva seleccionada?** Mediante `FormController.preparar(original, repository)`.

**31. ¿Cómo sabe la principal que se guardó?** `FormController.guardado()` devuelve el estado luego de cerrar la ventana.

**32. ¿Qué ocurre con fecha inválida?** El modelo lanza excepción que se captura y se muestra en la etiqueta de error.

**33. ¿Qué diferencia hay entre `App` y `Launcher`?** `Launcher` es punto de entrada para ejecutar; `App` implementa el ciclo de JavaFX y carga la ventana.

**34. ¿Qué hace `module-info.java`?** Declara dependencias y aperturas necesarias, incluida la reflexión de JavaFX FXML.

## EA3 — BD y persistencia

**35. ¿Qué es MER?** Modelo entidad-relación que representa tablas, claves y relaciones del dominio.

**36. ¿Qué tablas tienen?** `pisos`, `habitaciones`, `reservas`.

**37. ¿Qué es PK?** Clave primaria, identifica un registro sin ambigüedad.

**38. ¿Qué es FK?** Clave foránea que vincula una tabla con otra y protege la integridad.

**39. ¿Qué relación existe entre piso y habitación?** Uno a muchos: un piso tiene varias habitaciones.

**40. ¿Qué relación existe entre habitación y reserva?** Una habitación puede tener varias reservas en fechas no superpuestas según la regla de negocio.

**41. ¿Por qué no guardar el piso en cada reserva?** Ya se determina por la habitación; duplicarlo generaría redundancia.

**42. ¿Qué es JDBC?** API Java para conectarse y ejecutar operaciones contra una base relacional.

**43. ¿Dónde se configura MySQL?** En `db/ConexionBD.java`, con variables de entorno y valores locales por defecto.

**44. ¿Qué es DAO?** Interfaz/implementación que encapsula operaciones de datos.

**45. ¿Qué es Repository?** Componente que centraliza operaciones solicitadas por el controlador y delega en DAO.

**46. ¿Por qué el controlador no usa JDBC directamente?** Para separar presentación de acceso a datos y facilitar mantenimiento/pruebas.

**47. ¿Qué es PreparedStatement?** Sentencia preparada con parámetros `?` que reciben valores mediante `setString`, `setDate`, etc.

**48. ¿Qué evita SQL parametrizado?** Inyección por concatenación directa de valores y errores de conversión frecuentes.

**49. ¿Cómo recuperan objetos?** Iteran un `ResultSet`, leen columnas y crean instancias de `Reserva` y subtipo de `Habitacion`.

**50. ¿Cómo se obtiene el ID de una reserva?** Con `RETURN_GENERATED_KEYS` y `getGeneratedKeys()`.

**51. ¿Qué ocurre si se intenta editar un ID inexistente?** Se comprueba la cantidad de filas afectadas y se informa error.

**52. ¿Qué son `commit` y `rollback`?** Confirmar o revertir operaciones dentro de una transacción.

**53. ¿Cómo evitan una habitación ocupada?** Bloqueo transaccional de habitación y consulta de intervalos; no se guarda si hay conflicto.

**54. ¿El ComboBox muestra solo habitaciones libres?** No; muestra el catálogo y la validación ocurre al guardar.

**55. ¿Cómo demuestran persistencia?** Guardan, cierran, reabren y comprueban el dato en la tabla y en MySQL.

**56. ¿El mismo huésped puede reservar dos habitaciones?** Sí, el sistema actual no impone unicidad por documento; solo controla superposición por habitación.

**57. ¿El RUT se valida con módulo 11?** No, el documento solo se valida como texto obligatorio.

**58. ¿Qué harían para guardar una tarifa histórica?** Agregar atributos de tarifa acordada y total al registro transaccional con reglas de actualización apropiadas.

**59. ¿Qué seguridad de BD tiene?** FK, CHECK, UNIQUE, SQL parametrizado y controles transaccionales; no dispone de autorización por usuario ni cifrado de campos sensibles.

**60. ¿Cómo liberar recursos JDBC?** `try-with-resources` para Connection/PreparedStatement/ResultSet.

## Git y defensa

**61. ¿Por qué Git?** Para registrar la evolución, atribuir cambios y colaborar sin perder versiones.

**62. ¿Qué es una rama?** Línea de trabajo aislada que permite desarrollar un cambio antes de integrarlo.

**63. ¿Qué es merge?** Integración de cambios de una rama en otra.

**64. ¿Qué debe mostrar cada integrante?** Commits reales desde su cuenta, archivos modificados y su participación efectiva.

**65. ¿Qué contiene el ZIP?** Proyecto, código, configuración, SQL, MER y `.git` con historial completo.

**66. ¿Se puede leer diapositivas durante defensa?** No; los documentos exigen explicación con palabras propias.

**67. ¿Puede un integrante desconocer EA3?** No; el docente puede preguntar individualmente sobre las distintas experiencias.

---

# 21. Matriz de trazabilidad EA1–EA3

| Indicador/contenido | Evidencia en proyecto | Dónde mostrarlo | Acción de demostración |
|---|---|---|---|
| Clase abstracta | `Habitacion` | `model/Habitacion.java` | Explicar atributos compartidos |
| Herencia | 3 subclases | `Estandar/Superior/Suite.java` | Comparar tarifas |
| Interfaz | `Tarificable` | `model/Tarificable.java` | Mostrar contratos |
| Polimorfismo | `calcularTarifaNoche` | Subtipos | Invocar mismo método |
| Sobrecarga | Dos `calcularTotal` | `Tarificable.java` | Contrastar firmas |
| Colaboración | Reserva→Habitacion→Piso | Modelo | Navegar referencias |
| Colección tipada | `List`, `ObservableList` | DAO / Controller | Cargar tabla |
| Excepciones | `IllegalArgumentException`, `PersistenciaException` | Modelo/DAO/UI | Dato inválido |
| JavaFX | 2 ventanas FXML | `views` | Crear/editar |
| MVC | Modelo / Vista / Controller | Paquetes | Recorrido botón |
| Tabla observable | `TableView` y `ObservableList` | `MainController` | Buscar |
| Filtro vivo | `FilteredList` | `MainController` | Escribir texto |
| Transferencia entre controladores | `preparar` | `MainController` / `FormController` | Editar |
| MER | 3 tablas relacionadas | `hotelmanager.sql` y `docs/MER.md` | Leer PK/FK |
| JDBC | `ConexionBD` | `db` | Conectar MySQL |
| DAO | Contratos e implementaciones | `dao` | Mostrar métodos |
| Repository | `HotelRepository` | `repository` | Mostrar delegación |
| SQL parametrizado | `PreparedStatement` | `JdbcReservaDAO` | Mostrar `?` y setters |
| CRUD | Métodos de reserva | UI/Repository/DAO | Registrar, editar, eliminar |
| Persistencia | Tabla `reservas` | MySQL | Reiniciar |
| Git | Historial real | Git/hosting | Commits y merge |

---

# 22. Riesgos, pendientes y mejoras

| Prioridad | Riesgo o pendiente | Impacto | Acción recomendada |
|---|---|---|---|
| Crítica | El docente aún no aprueba el caso | Puede invalidar evaluación | Presentar ficha de sección 3 |
| Crítica | MySQL no disponible en presentación | No se evidencia EA3 | Probar equipo y credenciales antes |
| Alta | Proyecto local y ZIP pueden diferir | Capturas no coinciden con entrega | Generar ZIP desde última versión probada |
| Alta | Git no muestra contribución de ambos | Indicador Git afectado | Trabajar con commits auténticos |
| Alta | No se han registrado pruebas reales | Defensa menos sólida | Completar matriz sección 16 |
| Media | Formulario recortado en algunos tamaños | Usabilidad deficiente | Conservar ajuste local de Scene |
| Media | Documento RUT sin DV | Registros incorrectos posibles | Implementar validación futura |
| Media | Disponibilidad solo al guardar | UX menos intuitiva | Filtrar habitaciones por fechas |
| Media | No hay entidad de huéspedes | Datos repetidos | Normalizar en futura versión |
| Media | Total histórico recalculado | Posibles diferencias si cambian tarifas | Persistir tarifa de contrato |
| Media | Concurrencia no probada sistemáticamente | Riesgo bajo carga | Test multiconexión |
| Baja | Reportes y gráficos ausentes | No afectan alcance mínimo | Fase futura |

---

# 23. Conclusiones

HotelManager demuestra cómo integrar la programación orientada a objetos con una interfaz gráfica y almacenamiento relacional para resolver un proceso administrativo concreto. El uso de subtipos permite expresar diferencias reales de tarifa, mientras que las clases `Reserva`, `Habitacion` y `Piso` muestran colaboración y encapsulamiento. JavaFX entrega un flujo de registro y consulta, y la separación Repository/DAO concentra las operaciones de persistencia fuera de los controladores.

El proyecto está deliberadamente acotado al **CRUD de inscripciones de estadías**, con catálogo inicial de habitaciones y reglas de fechas, de manera que el equipo pueda explicarlo de principio a fin dentro de la evaluación. Las mejoras identificadas —RUT, disponibilidad anticipada, historial de tarifas, seguridad de cuentas y huéspedes independientes— son líneas de evolución, no funciones terminadas.

**Cierre defendible:** «La solución relaciona correctamente las tres experiencias del curso: modelamos el problema con objetos, lo presentamos mediante JavaFX/MVC y persistimos las operaciones con MySQL utilizando Repository, DAO y SQL parametrizado».

---

# 24. Checklists finales

## 24.1. Caso y documentación

- [ ] Docente aprobó expresamente HotelManager.
- [ ] Se registró nombre real de ambos integrantes.
- [ ] Se definió problema y alcance en una frase.
- [ ] Se mantienen excluidas las funciones que no alcanzan a implementarse.
- [ ] MER coincide con SQL real.
- [ ] PPT utiliza capturas reales y no afirma funcionalidades inexistentes.

## 24.2. Java / JavaFX

- [ ] SDK configurado para Java 21.
- [ ] Maven compila.
- [ ] `Launcher` abre la ventana.
- [ ] No aparece el error de `CONSTRAINED_RESIZE_POLICY`.
- [ ] Formulario no se corta (verificar Scene 610 × 650 en versión final local).
- [ ] Guardar/Editar/Eliminar funcionan.
- [ ] Filtro responde mientras se escribe.
- [ ] Mensajes de error son visibles.

## 24.3. MySQL

- [ ] Script SQL se ejecuta sin errores en el motor utilizado.
- [ ] Se crean exactamente las tablas esperadas.
- [ ] Se consultan 3 pisos y 6 habitaciones.
- [ ] CREATE persiste.
- [ ] UPDATE persiste al reiniciar.
- [ ] DELETE persiste.
- [ ] Se rechazan fechas inválidas y conflictos por habitación.
- [ ] MySQL apagado produce mensaje controlado.
- [ ] No se incluyen datos personales reales en la demo.

## 24.4. Git y AVA

- [ ] Repositorio **público** y accesible sin login.
- [ ] Ambos integrantes tienen aportes reales identificables.
- [ ] Se trabajó al menos una rama y se fusionó.
- [ ] Para máximo logro Git, al menos 10 commits reales del equipo distribuidos durante desarrollo.
- [ ] `.gitignore` excluye compilaciones y secretos.
- [ ] ZIP incluye `.git` (no solo código).
- [ ] ZIP incluye SQL y MER normalizado.
- [ ] Se verificó el ZIP abriéndolo antes de subir.
- [ ] Enlace público copiado en AVA.
- [ ] Entrega realizada dentro del plazo.

## 24.5. Defensa individual

- [ ] Ambos explican clase abstracta, interfaz, herencia, polimorfismo y sobrecarga.
- [ ] Ambos explican FXML, `@FXML`, MVC, filtro y ventana secundaria.
- [ ] Ambos explican PK, FK, 3FN, JDBC, DAO, Repository y PreparedStatement.
- [ ] Ambos recorren Guardar desde botón hasta MySQL.
- [ ] Ambos pueden mostrar archivos exactos sin buscarlos durante varios minutos.
- [ ] Ambos conocen las funcionalidades **no implementadas**.
- [ ] Se ensayaron las siete láminas en 12 minutos más margen.
- [ ] Ninguno depende de leer texto durante su exposición.

---

# 25. Anexos técnicos

## A. Comandos de referencia

```bash
# Desde la raíz donde está pom.xml
mvn clean compile
mvn test
mvn javafx:run

# Git
 git status
 git log --oneline --graph --decorate --all
 git branch -a
```

## B. Consulta de comprobación de disponibilidad para ejecutar manualmente

Sustituir los valores de ejemplo según la inscripción de prueba:

```sql
USE hotelmanager;
SELECT r.id, r.huesped, r.fecha_entrada, r.fecha_salida
FROM reservas r
JOIN habitaciones h ON h.id = r.habitacion_id
WHERE h.codigo = 'HAB-S301'
  AND r.fecha_entrada < '2027-01-08'
  AND r.fecha_salida > '2027-01-06';
```

Esta consulta de diagnóstico usa fechas de prueba fijas; **el código de la aplicación utiliza parámetros JDBC**.

## C. Vocabulario técnico esencial

| Término | Definición breve |
|---|---|
| POO | Programación mediante objetos con estado y comportamiento. |
| Clase abstracta | Clase base que no se instancia directamente. |
| Encapsulamiento | Protección y control del estado interno. |
| Herencia | Reutilización/especialización a partir de una clase base. |
| Polimorfismo | Misma operación con implementación según subtipo. |
| Interfaz | Contrato de comportamiento. |
| Sobrecarga | Mismo nombre de método, diferentes parámetros. |
| Sobrescritura | Nueva implementación de método heredado. |
| MVC | Separación de modelo, vista y controlador. |
| JavaFX | Framework de interfaces de escritorio Java. |
| FXML | Declaración estructural de controles JavaFX. |
| DAO | Patrón que abstrae operaciones contra origen de datos. |
| Repository | Coordinación/acceso a datos para capas superiores. |
| JDBC | API Java para interacción con BD relacional. |
| MER | Modelo entidad-relación. |
| PK | Clave primaria. |
| FK | Clave foránea. |
| 3FN | Tercera forma normal. |
| PreparedStatement | Consulta preparada con parámetros tipados. |
| Transacción | Unidad de operaciones confirmada o revertida. |
| Commit | Confirmación de una transacción. |
| Rollback | Reversión de una transacción. |
| ObservableList | Colección observable por controles JavaFX. |
| FilteredList | Vista filtrada de una colección. |
| CRUD | Crear, leer, actualizar y eliminar. |

## D. Fuentes documentales del presente informe

1. `Documento.pdf`: **Examen final DSY1102 — Programación Orientada a Objetos**. Secciones: modalidad; EA1, EA2, EA3; Git; pruebas; entrega y defensa.
2. `Documento2.pdf`: **EFT DSY1102 — Guía para definir el proyecto y preparar la defensa**. Secciones: ficha del caso; siete láminas y defensa individual.
3. `HotelManager_EFT/pom.xml` y `HotelManager_EFT/hotelmanager.sql`.
4. `HotelManager_EFT/src/main/java/cl/edu/hotelmanager/` y recursos asociados.
5. `HotelManager_EFT/docs/`: MER, propuesta y pruebas de referencia.

**Nota de control documental:** este texto describe el código disponible al preparar el informe. Antes de entregar o exponer, comparar contra la última versión de Git y actualizar capturas, versiones, nombres, evidencias y resultados. Nunca declarar ejecutada una prueba o publicada una rama sin evidencia real.
