package com.example.practica08_joinforce.repo;

import com.example.practica08_joinforce.mapper.EventoRowMapper;
import com.example.practica08_joinforce.model.Evento;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementación del repositorio {@link EventoRepositorio} que utiliza
 * {@link NamedParameterJdbcTemplate} para interactuar con la base de datos.
 *
 * <p>Esta clase define las operaciones CRUD (Crear, Leer, Actualizar y Eliminar)
 * sobre la tabla <strong>Evento</strong> del sistema JoinForce, mapeando los
 * resultados mediante {@link EventoRowMapper}.</p>
 *
 * <p>Es gestionada por Spring mediante la anotación {@code @Repository},
 * lo que permite su inyección automática en los servicios correspondientes.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
@Repository
public class EventoRepositorioImp implements EventoRepositorio {

    /** Objeto de acceso a datos con soporte para parámetros con nombre. */
    private final NamedParameterJdbcTemplate template;

    /**
     * Constructor que inyecta el componente {@link NamedParameterJdbcTemplate}.
     *
     * @param template instancia del template JDBC con soporte para parámetros con nombre
     */
    public EventoRepositorioImp(NamedParameterJdbcTemplate template) {
        this.template = template;
    }

    /**
     * Recupera todos los eventos registrados en la base de datos.
     *
     * @return una lista con todos los objetos {@link Evento}
     */
    @Override
    public List<Evento> findAll() {
        return template.query("SELECT * FROM Evento", new EventoRowMapper());
    }

    /**
     * Busca un evento según su identificador único.
     *
     * @param id identificador del evento a buscar
     * @return una lista con el evento encontrado (o vacía si no existe)
     */
    @Override
    public List<Evento> findId(int id) {
        final String sql = "SELECT * FROM Evento WHERE id_evento = :id_evento";
        Map<String, Object> params = new HashMap<>();
        params.put("id_evento", id);
        return template.query(sql, params, new EventoRowMapper());
    }

    /**
     * Inserta un nuevo evento en la base de datos.
     *
     * @param evento objeto {@link Evento} a insertar
     */
    @Override
    public void insertEvento(Evento evento) {
        final String sql = "INSERT INTO Evento (id_evento, no_edicion, fecha) " +
                "VALUES (:id_evento, :no_edicion, :fecha)";
        SqlParameterSource param = new MapSqlParameterSource()
                .addValue("id_evento", evento.getId_Evento())
                .addValue("no_edicion", evento.getNo_edicion())
                .addValue("fecha", evento.getFecha());
        template.update(sql, param);
    }

    /**
     * Actualiza la información de un evento existente.
     *
     * @param evento objeto {@link Evento} con los nuevos valores
     */
    @Override
    public void updateEvento(Evento evento) {
        final String sql = "UPDATE Evento " +
                "SET no_edicion = :no_edicion, fecha = :fecha " +
                "WHERE id_evento = :id_evento";
        SqlParameterSource param = new MapSqlParameterSource()
                .addValue("id_evento", evento.getId_Evento())
                .addValue("no_edicion", evento.getNo_edicion())
                .addValue("fecha", evento.getFecha());
        template.update(sql, param);
    }

    /**
     * Elimina un evento según su identificador.
     *
     * @param id identificador del evento a eliminar
     * @return número de filas afectadas por la operación
     */
    @Override
    public int deleteEventoById(int id) {
        final String sql = "DELETE FROM Evento WHERE id_evento = :id_evento";
        Map<String, Object> params = new HashMap<>();
        params.put("id_evento", id);
        return template.update(sql, params);
    }
}
