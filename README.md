# Sistema de Reservas de Vuelos

Aplicación de consola en Java para la gestión de reservas de vuelos con Hibernate y PostgreSQL. Desarrollada como práctica de la asignatura **Acceso a Datos (RA3 – Correspondencia objeto-relacional)** del ciclo **2º DAM** del I.E.S. El Cañaveral.

## Descripción

El programa permite a un cliente registrarse o identificarse por DNI, consultar sus reservas previas y crear una nueva reserva de vuelo seleccionando aeropuerto de origen, vuelo, asientos y pasajeros. El precio de cada billete se calcula automáticamente aplicando suplementos por clase y descuentos por edad y fidelidad.

## Funcionalidades

- **Registro / identificación de cliente** mediante DNI. Si ya existe, se muestran sus reservas previas.
- **Selección de vuelo** por aeropuerto de origen, mostrando destino, fechas, precio base y tripulación, excluyendo vuelos cancelados y ordenados por fecha de salida.
- **Selección de asientos libres** del avión que opera el vuelo, con su suplemento por clase.
- **Reserva con varios pasajeros**, reutilizando los datos del cliente cuando el DNI coincide.
- **Cálculo de precios** con descuentos y **resumen total** antes de confirmar.
- **Persistencia transaccional** de la reserva junto con sus pasajeros y billetes (todo o nada).
- **Generación de código de reserva** único de 6 caracteres alfanuméricos en mayúsculas.

## Stack tecnológico

| Componente        | Versión         |
|-------------------|-----------------|
| Java              | 21              |
| Maven             | Gestión de build |
| Hibernate ORM     | 6.1.6.Final     |
| PostgreSQL Driver | 42.7.15         |
| Lombok            | 1.18.38         |
| JUnit 5           | 5.14.4          |
| PMD / Checkstyle  | Calidad de código |
| ArchUnit          | 1.2.2           |

Base de datos: **PostgreSQL**, esquema `gestion_vuelos`, conexión vía c3p0.

## Estructura del proyecto

```
src/main/java/org/educa/
├── Main.java                     # Punto de entrada (interfaz de consola)
├── configuration/
│   └── HibernateConfiguration.java
├── dao/                          # Interfaces + implementaciones (acceso a datos)
│   ├── AeropuertoDAO(Impl).java
│   ├── AsientoDAO(Impl).java
│   ├── ClienteDAO(Impl).java
│   ├── ReservaDAO(Impl).java
│   └── VueloDAO(Impl).java
├── entity/                       # Entidades JPA y enumerados
│   ├── AeropuertoEntity, AsientoEntity, AvionEntity
│   ├── BilleteEntity, ClienteEntity, PasajeroEntity
│   ├── ReservaEntity, TripulanteEntity, VueloEntity
│   └── ClaseAsiento, EstadoReserva, EstadoVuelo, RolTripulante
├── service/                      # Lógica de negocio
│   ├── AeropuertoService, AsientoService, BilleteService
│   ├── ClienteService, ReservaService, VueloService
└── util/
    └── ReservaUtils.java         # Generación del código de reserva
src/main/resources/
└── hibernate.cfg.xml             # Configuración de Hibernate
```

## Arquitectura

El proyecto sigue una arquitectura por capas:

```
Main (consola) → Service (negocio) → DAO (persistencia) → Hibernate → PostgreSQL
```

- **Main**: interacción con el usuario por teclado. No contiene lógica de negocio.
- **Service**: reglas de negocio (precios, descuentos, generación de códigos, transacciones).
- **DAO**: consultas HQL y operaciones de persistencia.
- **Entity**: modelo objeto-relacional mapeado con anotaciones JPA.

## Modelo de datos

Relaciones principales:

- `Cliente` **1 — N** `Reserva`
- `Reserva` **1 — N** `Pasajero` (guardado en cascada)
- `Pasajero` **1 — N** `Billete` (guardado en cascada)
- `Billete` **N — 1** `Vuelo`, `Asiento`, `Pasajero`
- `Vuelo` **N — 1** `Aeropuerto` (origen y destino), `Avion`
- `Vuelo` **N — M** `Tripulante`
- `Asiento` **N — 1** `Avion`

## Reglas de negocio

**Precio base del vuelo:** `0,75 €` por cada minuto entre salida y llegada.

**Suplemento por clase de asiento:**

| Clase           | Suplemento |
|-----------------|-----------|
| TURISTA         | +0 €      |
| PREMIUM_ECONOMY | +35 €     |
| BUSINESS        | +120 €    |
| FIRST           | +250 €    |

**Descuentos (en este orden):**

1. Menor de 12 años en la fecha de salida → **20 %**.
2. Cliente con más de 3 reservas previas → **10 %** sobre el precio ya rebajado.

El precio final se redondea a 2 decimales (`HALF_UP`).

## Requisitos previos

- JDK 21
- Maven 3.9+
- PostgreSQL con el esquema `gestion_vuelos` y los datos cargados

## Configuración de la base de datos

Edita `src/main/resources/hibernate.cfg.xml` con tus credenciales:

```xml
<property name="hibernate.connection.url">jdbc:postgresql://localhost:15432/postgres?stringtype=unspecified</property>
<property name="hibernate.connection.username">postgres</property>
<property name="hibernate.connection.password">2DAMAD</property>
<property name="hibernate.default_schema">gestion_vuelos</property>
```

## Compilación y ejecución

Compilar el proyecto:

```bash
mvn clean compile
```

Ejecutar la aplicación (desde el IDE ejecutando `org.educa.Main`, o con Maven):

```bash
mvn compile org.codehaus.mojo:exec-maven-plugin:3.1.0:java -Dexec.mainClass=org.educa.Main
```

## Uso

1. Introduce el DNI del cliente.
2. Si no existe, se solicitarán sus datos para darlo de alta; si existe, se mostrarán sus reservas previas.
3. Elige el aeropuerto de origen y, a continuación, el vuelo.
4. Añade uno o varios pasajeros y asigna un asiento libre a cada uno.
5. Revisa el resumen con el precio de cada billete y el total.
6. Confirma la reserva para guardarla en la base de datos.

## Calidad de código

El `pom.xml` incluye configuración de **PMD**, **Checkstyle** y **ArchUnit** para el análisis estático y de arquitectura. Actualmente no existen pruebas en `src/test`.

## Contexto académico

- **Asignatura:** Acceso a Datos
- **RA:** RA3 – Correspondencia objeto-relacional
- **Curso:** 2º DAM, 2026/2027
- **Centro:** I.E.S. El Cañaveral
- **Autor:** Víctor Rodríguez Bon
