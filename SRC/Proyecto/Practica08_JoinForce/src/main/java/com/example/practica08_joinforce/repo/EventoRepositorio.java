package com.example.practica08_joinforce.repo;

import com.example.practica08_joinforce.model.Evento;
import java.util.List;

/**
 * Interfaz del repositorio para la entidad {@link Evento}.
 *
 * <p>Define las operaciones de acceso y manipulación de datos relacionadas con
 * los eventos dentro del sistema JoinForce. Las implementaciones de esta
 * interfaz son responsables de realizar las operaciones CRUD (Crear, Leer,
 * Actualizar y Eliminar) sobre la tabla de eventos en la base de datos.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
public interface EventoRepositorio {

    /**
     * Obtiene la lista completa de eventos registrados.
     *
     * @return una lista con todos los eventos almacenados
     */
    List<Evento> findAll();

    /**
     * Busca eventos según su identificador único.
     *
     * @param id identificador del evento a buscar
     * @return una lista con el evento encontrado (o vacía si no existe)
     */
    List<Evento> findId(int id);

    /**
     * Inserta un nuevo evento en la base de datos.
     *
     * @param evento objeto {@link Evento} a insertar
     */
    void insertEvento(Evento evento);

    /**
     * Actualiza los datos de un evento existente.
     *
     * @param evento objeto {@link Evento} con la información actualizada
     */
    void updateEvento(Evento evento);

    /**
     * Elimina un evento de la base de datos según su identificador.
     *
     * @param id identificador del evento a eliminar
     * @return número de filas afectadas por la operación
     */
    int deleteEventoById(int id);
}
