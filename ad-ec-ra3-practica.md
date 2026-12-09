## I.E.S. EL CAÑAVERAL – Grupo: 2º DAM - Acceso a datos.

Curso: 2026/2027

## Práctica RA3-Correspondencia objeto-relacional

Usando Hibernate, realice los siguientes apartados.

Fecha: 03/12/2026

## 1 Apartado 1 (2 puntos)

Cree un programa para realizar reservas de vuelos. Para ello, el sistema solicitará el DNI del cliente y comprobará si ya es cliente. Si no lo es, el sistema solicitará los datos del cliente (nombre, primer apellido, segundo apellido, email y teléfono) para darlo de alta. Si el cliente ya estaba registrado en el sistema, mostrará una lista con todas sus reservas previas, indicando el código de la reserva, la fecha, su estado y el número de pasajeros.

Las reservas previas se obtienen a través de la relación del cliente con sus reservas, y tanto las reservas como sus pasajeros deben poder recorrerse después de cerrar la sesión de Hibernate.

## 2 Apartado 2 (2.5 puntos)

Una vez el cliente esté registrado en el sistema se le mostrará el proceso de reserva.

Se le pedirá el aeropuerto de origen, mostrando los aeropuertos que hay en el sistema:

- 1. MAD - Adolfo Suárez Madrid-Barajas (Madrid)

- 2. BCN - Josep Tarradellas Barcelona-El Prat (Barcelona)

- 3. SVQ - San Pablo (Sevilla)

- 4. BIO - Bilbao (Bilbao)

- 5. CDG - Charles de Gaulle (París)

- 6. …

Una vez se elija el aeropuerto, se mostrarán los vuelos que salen de él y que no estén cancelados, ordenados por fecha de salida, indicando el aeropuerto de destino, la fecha y hora de salida y de llegada, el precio base del vuelo y su tripulación:

- 1. IB3100 MAD -> BCN (Barcelona) | Salida: 15/10/2026 07:00 | Llegada: 15/10/2026 08:15 (56.25€)

- 2. IB3450 MAD -> CDG (París) | Salida: 15/10/2026 11:00 | Llegada: 15/10/2026 13:10 (97.50€)

- 3. IB3620 MAD -> FCO (Roma) | Salida: 16/10/2026 15:30 | Llegada: 16/10/2026 18:05 (116.25€)


## I.E.S. EL CAÑAVERAL – Grupo: 2º DAM - Acceso a datos.

Curso: 2026/2027

## Práctica RA3-Correspondencia objeto-relacional

Debajo de cada vuelo se muestra el rol, el nombre y el primer apellido de cada miembro de su tripulación. Por ejemplo, para el vuelo IB3450:

- COMANDANTE: Alejandro Martínez

- PRIMER_OFICIAL: David Sánchez

- JEFE_CABINA: Sofía Molina

- TRIPULANTE_CABINA: Lucía Castro

El precio base del vuelo se calcula según su duración:

- 0,75¬ por cada minuto de vuelo (tiempo transcurrido entre la fecha de salida y la de llegada).

Fecha: 03/12/2026

## 3 Apartado 3 (2 puntos)

Una vez elegido el vuelo se muestran los asientos libres del avión que realiza ese vuelo, es decir, los asientos del avión que todavía no tienen un billete vendido para ese vuelo:

- 1. 1C - BUSINESS (+120.00€)

- 2. 1D - BUSINESS (+120.00€)

- 3. 3A - TURISTA (+0.00€)

- 4. …

Cada asiento tiene un suplemento que depende de su clase:

- TURISTA (0¬)

- PREMIUM_ECONOMY (35¬)

- BUSINESS (120¬)

- FIRST (250¬)

## 4 Apartado 4 (3.5 puntos)

La reserva puede incluir varios pasajeros. Para cada pasajero se pedirán su DNI, nombre, apellidos, email, teléfono y fecha de nacimiento (si el DNI coincide con el del cliente, se reutilizan los datos del cliente y solo se pide la fecha de nacimiento) y se elegirá su asiento entre los que siguen libres. El precio del billete de cada pasajero se calcula teniendo en cuenta:

- El precio base del vuelo elegido.

- El suplemento del asiento elegido.


I.E.S. EL CAÑAVERAL – Grupo: 2º DAM - Acceso a datos.

Curso: 2026/2027

## Práctica RA3-Correspondencia objeto-relacional

- Si el pasajero tiene menos de 12 años en la fecha de salida del vuelo se le hace un descuento infantil del 20%.

- Si el cliente tiene más de 3 reservas previas se le hace un descuento del 10%.

- Los descuentos se aplican en ese orden (primero el infantil y después el de reservas previas sobre el precio ya rebajado) y el precio final se redondea a 2 decimales.

Ejemplo: vuelo IB3450 (130 minutos → 97.50€) en un asiento BUSINESS (+120.00€) = 217.50€. Si el pasajero tiene menos de 12 años: 174.00€. Si además el cliente tiene más de 3 reservas previas: 156.60€.

Por último, se muestra un resumen con el precio del billete de cada pasajero y el precio total de la reserva. Si el cliente acepta, se guarda la reserva confirmada, con la fecha actual y un código de 6 caracteres alfanuméricos en mayúsculas generado aleatoriamente, que no puede coincidir con el de ninguna reserva existente.

Los pasajeros y sus billetes se deben guardar en cascada al guardar la reserva, en una única transacción: si falla cualquiera de las inserciones, no debe quedar nada guardado.

Fecha: 03/12/2026

## 5 ENTREGA

Descarga el proyecto Maven que encontraras en el aula virtual y modifica el nombre del proyecto por:

- ad-ec-ra3-practica-apellidos-nombre.

Recuerda que tienes que cambiar el nombre del proyecto, el de la carpeta y el valor del artifactId en el pom.xml Tenga en cuenta que NO puedes usar tildes, eñes u otros caracteres especiales, que pueda contener tu nombre. Ejemplo: Pedro José de los Robles Cañete-Poblador

- ad-ec-ra3-practica-de-los-robles-canete-poblador-pedro-jose

Tenga en cuenta que NO se pueden realizar cambios en el main, ni en la signatura de los métodos del servicio. NO se permite la creación de nuevos servicios. Tampoco se permite cambiar el orden de los atributos de las entidades, ni modificar su nombre o tipo.

Una vez finalizada la práctica, comprime el proyecto con el siguiente formato:

- ad-ec-ra3-practica-apellidos-nombre.zip

Ejemplo: Pedro José de los Robles Cañete-Poblador:

- ad-ec-ra3-practica-de-los-robles-canete-poblador-pedro-jose.zip


I.E.S. EL CAÑAVERAL – Grupo: 2º DAM - Acceso a datos.

Curso: 2026/2027

## Práctica RA3-Correspondencia objeto-relacional

Fecha: 03/12/2026

Se tendrá en cuenta para la puntuación de cada actividad el uso de una arquitectura como las que hemos visto en clase, con separación de capas y uso de DAOs. Así como, la mantenibilidad y eficiencia del programa. Recuerda que la práctica es individual y que si el proyecto tiene errores de compilación la nota del RA será de 0.
