package com.example.practica08_joinforce.controller;

import com.example.practica08_joinforce.model.Evento;
import com.example.practica08_joinforce.service.EventoServicio;
import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la entidad {@link Evento}.
 *
 * <p>Expone los endpoints HTTP que permiten realizar operaciones CRUD
 * (Crear, Leer, Actualizar y Eliminar) sobre los eventos registrados
 * en el sistema JoinForce.</p>
 *
 * <p>Utiliza el servicio {@link EventoServicio} para delegar la lógica
 * de negocio y gestionar la comunicación con la capa de repositorios.</p>
 *
 * <p>Todos los endpoints están mapeados bajo la ruta base
 * <strong>/postgresApp</strong>.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
@RestController
@RequestMapping("/postgresApp")
public class EventoController {

    /** Servicio encargado de la gestión de eventos. */
    @Resource
    EventoServicio eventoSer;

    /**
     * Obtiene la lista completa de eventos registrados.
     *
     * @return lista de objetos {@link Evento}
     */
    @GetMapping(value = "/getAllEvento")
    public List<Evento> getEventos() {
        return eventoSer.findAll();
    }

    /**
     * Obtiene la información de un evento específico por su identificador.
     *
     * @param id identificador del evento
     * @return lista con el evento encontrado (o vacía si no existe)
     */
    @GetMapping("/evento/getEventoPor{id}")
    public List<Evento> getEventoId(@PathVariable int id) {
        return eventoSer.findId(id);
    }

    /**
     * Crea un nuevo evento en el sistema.
     *
     * @param evento objeto {@link Evento} con los datos del nuevo evento
     */
    @PostMapping(value = "/createEvento")
    public void createEvento(@RequestBody Evento evento) {
        eventoSer.insertEvento(evento);
    }

    /**
     * Actualiza la información de un evento existente.
     *
     * @param id identificador del evento a actualizar
     * @param evento objeto {@link Evento} con los nuevos valores
     */
    @PutMapping("/evento/{id}")
    public void updateEvento(@PathVariable int id, @RequestBody Evento evento) {
        evento.setId_Evento(id);
        eventoSer.updateEvento(evento);
    }

    /**
     * Elimina un evento del sistema según su identificador.
     *
     * @param id identificador del evento a eliminar
     * @return respuesta con código HTTP 204 (No Content) si se elimina correctamente,
     *         o 404 (Not Found) si el evento no existe
     */
    @DeleteMapping("/evento/{id}")
    public ResponseEntity<Void> deleteEvento(@PathVariable int id) {
        int rows = eventoSer.deleteEventoById(id);
        if (rows == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
