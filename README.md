# Concesionaria

Aplicación de escritorio en Java Swing para administrar los automóviles de una concesionaria.
Permite dar de alta, consultar, modificar y eliminar autos, guardando todo en MySQL con JPA (EclipseLink).

## Funcionalidades

- **Alta de automóviles:** carga de modelo, marca, color, motor, patente y cantidad de puertas.
- **Consulta:** tabla con todos los automóviles registrados, con botón para actualizarla.
- **Modificación:** edición de los datos del automóvil seleccionado en la tabla.
- **Baja:** eliminación del automóvil seleccionado.

## Tecnologías

- Java Swing (formularios diseñados con NetBeans)
- JPA 2.2 con EclipseLink 2.7
- MySQL (conector `mysql-connector-j`)
- Maven

## Estructura

| Paquete | Contenido |
|---|---|
| `igu` | Pantallas: `Principal`, `AltaAutomovil`, `ConsultaAutomovil`, `ModificarAutomovil` |
| `logica` | Entidad `Automovil` y `ControladorLogica` |
| `persistencia` | `AutomovilJpaController` y `ControladorPersistencia` |

## Requisitos

- JDK 26 o superior
- Apache NetBeans (o Maven desde la terminal)
- XAMPP con MySQL

## Cómo ejecutarlo

1. Iniciar MySQL desde el panel de XAMPP.
2. En phpMyAdmin, crear una base vacía llamada `concesionaria`.
3. Abrir el proyecto en NetBeans y ejecutarlo con **Run** (o `mvn compile exec:java` desde la terminal).

Las tablas se crean solas la primera vez que se ejecuta. La conexión usa el usuario `root` sin contraseña, que es la configuración por defecto de XAMPP. Si tu MySQL usa otros datos, cambialos en `src/main/resources/META-INF/persistence.xml`.
