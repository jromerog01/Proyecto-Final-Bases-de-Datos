# Proyecto Final BDD — Torneo Pokémon GO

Proyecto final de **Fundamentos de Bases de Datos** desarrollado por el equipo **JoinForce**.  
El entregable principal es una **base de datos relacional en PostgreSQL** para administrar un torneo de Pokémon GO de la Solrock Battle Association (SBA) de la UNAM.

## Información Académica

- **Materia:** Fundamentos de Bases de Datos
- **Proyecto:** Torneo Pokémon GO
- **Equipo:** JoinForce
- **Semestre:** 2026-1
- **Grupo:** 7123
- **Profesor:** Gerardo Aviles Rosas
- **Integrantes:**
  - Cruz Campos Pablo Isaías — `424022084`
  - Guzmán Ramirez Diego Arturo — `321182324`
  - Romero Godoy Jesús Antonio — `321144292`
  - Salgado González Edgar — `321277086`
  - Valencia Pérez Guillermo Emanuel — `321018689`

## Objetivo

Diseñar e implementar una base de datos robusta, consistente y centralizada para reemplazar registros manuales del Torneo Pokémon GO. El sistema modela y permite consultar información sobre:

- Participantes, visitantes y personal organizador.
- Cuentas de Pokémon GO, equipos y Pokémon registrados.
- Torneos de pelea, distancia recorrida y captura de shinys.
- Eventos, ediciones, locaciones, asistencia y registros.
- Ventas de comida, vendedores, ganancias e inventario.
- Premios, ganadores, enfrentamientos y desempeño de participantes.

## Base de Datos

El núcleo del proyecto está en los scripts SQL ubicados en `SQL/`.

| Archivo | Propósito | Contenido principal |
| --- | --- | --- |
| `SQL/ddl_torneo_pokemon.sql` | Definición del esquema | 34 tablas, llaves primarias, llaves foráneas, `CHECK`, `NOT NULL` y reglas de integridad |
| `SQL/dml_torneo_pokemon.sql` | Poblamiento de datos | Más de 70,000 sentencias `INSERT` para simular operación del torneo |
| `SQL/dql_torneo_pokemon.sql` | Consultas analíticas | Consultas solicitadas y propias para reportes, rankings, ventas, asistencia y rendimiento |
| `SQL/progdb_torneo_pokemon.sql` | Programación de BD | Triggers, funciones y procedimientos almacenados en PL/pgSQL |

## Documentación y Diagramas

- `README_JoinForce.pdf`: portada del equipo.
- `Docs/reporte_torneo_pokemon.pdf`: reporte completo del proyecto, con modelo conceptual, lógico, físico, consultas y programación de la base de datos.
- `Diagramas/mer_torneo_pokemon.png`: Modelo Entidad-Relación.
- `Diagramas/mr_torneo_pokemon.png`: Modelo Relacional.
- `Diagramas/*.drawio`: fuentes editables de los diagramas.

## Modelo de Datos

El modelo parte del caso de uso del Torneo Pokémon GO y separa los conceptos del dominio en entidades relacionadas. La base no es solo almacenamiento plano: incluye especializaciones, relaciones N:M, tablas de asistencia, compras, torneos y participación.

### Áreas del Modelo

- **Personas y personal:** `Cuidador`, `Limpiador`, `Registrador`, `Vendedor`, correos y teléfonos por tipo de personal.
- **Eventos:** `Evento` y relaciones de trabajo del personal con cada edición.
- **Torneos:** `Torneo_Shinys`, `Torneo_Distancia`, `Torneo_Pelea`, `Captura`, `Distancia_Recorrida`, `Pelea` y `Participar_Pelea`.
- **Participantes Pokémon GO:** `Cuenta_PokemonGO`, `Equipo_Pokemon` y `Pokemon`.
- **Visitantes y asistencia:** `Visitante`, `Asistir_Visitante` y `Asistir_Participante`.
- **Ventas e inventario:** `Comida`, `Comprar_Visitante` y `Comprar_Participante`.
- **Operación del evento:** inscripciones, vendedores, compras, premios, ganancias y registros por locación.

### Tablas del Esquema

El DDL define las siguientes tablas:

`Cuidador`, `Limpiador`, `Registrador`, `Vendedor`, `Correo_Cuidador`, `Telefono_Cuidador`, `Correo_Limpiador`, `Telefono_Limpiador`, `Correo_Registrador`, `Telefono_Registrador`, `Correo_Vendedor`, `Telefono_Vendedor`, `Evento`, `Trabaja_Cuidador`, `Trabaja_Limpiador`, `Trabaja_Registrador`, `Trabaja_Vendedor`, `Torneo_Shinys`, `Torneo_Distancia`, `Torneo_Pelea`, `Inscribir_Participante`, `Equipo_Pokemon`, `Visitante`, `Pokemon`, `Captura`, `Distancia_Recorrida`, `Pelea`, `Comida`, `Cuenta_PokemonGO`, `Asistir_Visitante`, `Asistir_Participante`, `Comprar_Visitante`, `Comprar_Participante`, `Participar_Pelea`.

## Reglas de Negocio Implementadas en la Base

La lógica importante se implementa directamente en PostgreSQL, no en la API. Esto es deliberado: el objetivo es demostrar diseño y programación de bases de datos.

- **Exclusividad del torneo de pelea:** una persona que participa en pelea no puede participar en shinys ni distancia; shinys y distancia sí pueden combinarse.
- **Ganancia de evento:** cada compra actualiza automáticamente `Evento.Ganancia` usando `Cantidad * Precio_sinIVA * 1.16`.
- **Ganancia de vendedor:** cada compra actualiza automáticamente la ganancia acumulada del vendedor correspondiente.
- **Integridad de datos personales:** restricciones para sexo (`M`, `F`, `X`), edad máxima, código postal, teléfonos y correos.
- **Restricciones operativas:** horarios válidos, locaciones válidas (`Entrada CU`, `Rectoría`, `Universum`), salarios no negativos y premios no negativos.
- **Fechas:** eventos y registros se validan para evitar fechas inválidas según las reglas del esquema.
- **Ventas:** la comida se modela con precio sin IVA y cálculo de precio con IVA; los perecederos consideran fecha de caducidad.

## Programación de la Base de Datos

`practica08/SQL/progdb_torneo_pokemon.sql` contiene:

### Funciones

- `evitar_pelea_en_Shinys_o_Distancia()`
- `evitar_otro_torneo_en_pelea()`
- `actualizar_ganancia_evento()`
- `actualizar_ganancia_vendedor()`

### Triggers

- `tg_captura_sin_participantes_de_pelea`
- `tg_distancia_sin_participantes_de_pelea`
- `tg_pelea_solo_participantes`
- `trg_actualizar_ganancia_visitante`
- `trg_actualizar_ganancia_participante`
- `trg_nueva_ganancia_visitante`
- `trg_nueva_ganancia_participante`

### Procedimientos Almacenados

- `ganadorPelea(id1, id2, torneo, fase)`: simula una pelea entre dos participantes a partir de los puntos de combate de sus Pokémon, registra ganador, perdedor y participación.
- `simulacionTorneo8(id1, id2, id3, id4, id5, id6, id7, id8, torneo)`: simula un torneo de eliminación directa con ocho competidores: cuartos, semifinales y final.

## Consultas DQL

El archivo `practica08/SQL/dql_torneo_pokemon.sql` reúne consultas para análisis y reportes. Incluye consultas solicitadas por el caso de uso y consultas propias del equipo.

Ejemplos de análisis incluidos:

- Porcentaje de participantes por equipo Pokémon GO: Sabiduría, Instinto y Valor.
- Ingresos diarios, semanales y mensuales.
- Ventas realizadas por vendedor.
- Participantes con más de una cuenta Pokémon GO.
- Enfrentamientos registrados y ganadores.
- Especies más utilizadas en torneos de pelea.
- Participantes que llegaron a todos los checkpoints.
- Registros por locación y horario.
- Horarios con más capturas.
- Ganancia total por ventas.
- Pago a registradores según personas registradas.
- Edad promedio de visitantes.
- Ganadores por torneo y premios recibidos.
- Ranking de capturas shiny.
- Ranking de distancia recorrida.
- Asistencia por facultad.
- Ventas por vendedor y método de pago.
- Ranking de equipos Pokémon por CP promedio y total.
- Participantes multitorneo.
- Efectividad de especies en combate.
- Productos no vendidos y productos perecederos próximos a caducar.

## Complemento: API REST en Spring Boot

La API REST existe para demostrar cómo una aplicación puede consumir parte de la base de datos. No reemplaza ni contiene la lógica principal del proyecto: la lógica fuerte está en SQL y PL/pgSQL.

La aplicación está en:

`practica08/SRC/Proyecto/Practica08_JoinForce`


### Capas del Complemento

- `controller`: expone endpoints HTTP.
- `service`: capa intermedia para operaciones de negocio simples.
- `repo`: acceso a datos con `NamedParameterJdbcTemplate`.
- `mapper`: mapeo de filas SQL a objetos Java.
- `model`: modelos Java (`Evento`, `Cuidador`).
- `resources/static`: interfaz web sencilla para consumir la API.



### Endpoints

Base URL:

```text
http://localhost:8080/postgresApp
```

#### Evento

| Método | Endpoint | Descripción |
| --- | --- | --- |
| `GET` | `/getAllEvento` | Lista todos los eventos |
| `GET` | `/evento/getEventoPor{id}` | Busca evento por `id_Evento` |
| `POST` | `/createEvento` | Crea un evento |
| `PUT` | `/evento/{id}` | Actualiza un evento |
| `DELETE` | `/evento/{id}` | Elimina un evento |


#### Cuidador

| Método | Endpoint | Descripción |
| --- | --- | --- |
| `GET` | `/cuidador` | Lista todos los cuidadores |
| `GET` | `/cuidador/{id}` | Busca cuidador por `id_Individuo` |
| `POST` | `/cuidador` | Crea un cuidador |
| `PUT` | `/cuidador/{id}` | Actualiza un cuidador |
| `DELETE` | `/cuidador/{id}` | Elimina un cuidador |


La interfaz consume los endpoints de `Evento` y `Cuidador` mediante `fetch` en `src/main/resources/static/app.js`.

### Swagger/OpenAPI

Con la aplicación levantada, la documentación generada por Springdoc esta disponible en:

```text
http://localhost:8080/swagger-ui/index.html
```

## Requisitos

### Para la Base de Datos

- PostgreSQL
- Cliente `psql` o una herramienta equivalente como pgAdmin/DataGrip/DBeaver
- Base de datos local creada para cargar los scripts

### Para la API REST

- JDK 17 o superior
- Maven Wrapper incluido en el proyecto
- PostgreSQL corriendo y accesible desde la configuración de Spring

## Estructura del Repositorio

```text
.
├── pom.xml
└── practica08
    ├── Diagramas
    │   ├── mer_torneo_pokemon.drawio
    │   ├── mer_torneo_pokemon.png
    │   ├── mr_torneo_pokemon.drawio
    │   └── mr_torneo_pokemon.png
    ├── Docs
    │   └── reporte_torneo_pokemon.pdf
    ├── README_JoinForce.pdf
    ├── SQL
    │   ├── ddl_torneo_pokemon.sql
    │   ├── dml_torneo_pokemon.sql
    │   ├── dql_torneo_pokemon.sql
    │   └── progdb_torneo_pokemon.sql
    └── SRC
        └── Proyecto
            └── Practica08_JoinForce
                ├── pom.xml
                ├── src/main/java/com/example/practica08_joinforce
                └── src/main/resources
```

## Estado de Compilación

Validado con:

```bash
./mvnw clean package
```

Resultado:

```text
BUILD SUCCESS
```

También se validó el arranque de Spring Boot con Tomcat en el puerto `8080`.