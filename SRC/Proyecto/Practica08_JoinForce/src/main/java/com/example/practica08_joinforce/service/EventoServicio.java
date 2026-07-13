package com.example.practica08_joinforce.service;

import com.example.practica08_joinforce.model.Evento;
import java.util.List;

/**
 * Interfaz del servicio para la entidad {@link Evento}.
 *
 * <p>Define las operaciones de negocio relacionadas con los eventos
 * dentro del sistema JoinForce. Las implementaciones de esta interfaz
 * actúan como intermediarias entre los controladores y los repositorios,
 * aplicando la lógica de negocio necesaria antes de interactuar con la base de datos.</p>
 *
 * <p>Incluye los métodos CRUD (Crear, Leer, Actualizar y Eliminar)
 * para gestionar los eventos registrados en el sistema.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
public interface EventoServicio {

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
     * Inserta un nuevo evento en el sistema.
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
     * Elimina un evento del sistema según su identificador.
     *
     * @param id identificador del evento a eliminar
     * @return número de registros eliminados
     */
    int deleteEventoById(int id);
}
