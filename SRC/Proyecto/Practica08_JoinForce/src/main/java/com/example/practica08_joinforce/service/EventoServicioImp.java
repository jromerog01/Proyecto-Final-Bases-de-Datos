package com.example.practica08_joinforce.service;

import com.example.practica08_joinforce.model.Evento;
import com.example.practica08_joinforce.repo.EventoRepositorio;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación del servicio {@link EventoServicio} para la entidad {@link Evento}.
 *
 * <p>Esta clase actúa como capa intermedia entre el controlador y el repositorio,
 * gestionando la lógica de negocio relacionada con los eventos dentro del
 * sistema JoinForce.</p>
 *
 * <p>Está anotada con {@code @Service} para permitir su detección automática
 * por el contenedor de Spring y su inyección en los controladores.</p>
 *
 * <p>Utiliza el repositorio {@link EventoRepositorio} para ejecutar
 * las operaciones CRUD sobre la base de datos.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
@Service
public class EventoServicioImp implements EventoServicio {

    /** Repositorio encargado del acceso a datos de eventos. */
    @Resource
    EventoRepositorio eventoRep;

    /**
     * Obtiene la lista completa de eventos registrados.
     *
     * @return una lista con todos los eventos almacenados
     */
    @Override
    public List<Evento> findAll() {
        return eventoRep.findAll();
    }

    /**
     * Busca eventos según su identificador único.
     *
     * @param id identificador del evento a buscar
     * @return una lista con el evento encontrado (o vacía si no existe)
     */
    @Override
    public List<Evento> findId(int id) {
        return eventoRep.findId(id);
    }

    /**
     * Inserta un nuevo evento en la base de datos.
     *
     * @param evento objeto {@link Evento} a insertar
     */
    @Override
    public void insertEvento(Evento evento) {
        eventoRep.insertEvento(evento);
    }

    /**
     * Actualiza los datos de un evento existente.
     *
     * @param evento objeto {@link Evento} con la información actualizada
     */
    @Override
    public void updateEvento(Evento evento) {
        eventoRep.updateEvento(evento);
    }

    /**
     * Elimina un evento del sistema según su identificador.
     *
     * @param id identificador del evento a eliminar
     * @return número de registros eliminados
     */
    @Override
    public int deleteEventoById(int id) {
        return eventoRep.deleteEventoById(id);
    }
}
