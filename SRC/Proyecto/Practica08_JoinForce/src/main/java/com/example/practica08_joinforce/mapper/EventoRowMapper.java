package com.example.practica08_joinforce.mapper;

import com.example.practica08_joinforce.model.Evento;
import org.springframework.jdbc.core.RowMapper;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Implementación de {@link RowMapper} para la entidad {@link Evento}.
 *
 * <p>Esta clase se encarga de mapear los registros obtenidos de la tabla
 * <strong>Evento</strong> en la base de datos hacia objetos de tipo
 * {@link Evento}. Es utilizada por el repositorio para transformar
 * automáticamente los resultados de las consultas SQL en instancias del modelo.</p>
 *
 * <p>Convierte correctamente los tipos SQL a tipos Java, por ejemplo,
 * {@code java.sql.Date} a {@code java.time.LocalDate}.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
public class EventoRowMapper implements RowMapper<Evento> {

    /**
     * Mapea una fila del {@link ResultSet} a un objeto {@link Evento}.
     *
     * @param rs objeto {@link ResultSet} que contiene los datos de la fila actual
     * @param rowNum número de fila actual en el resultado
     * @return una instancia de {@link Evento} con los valores mapeados desde la base de datos
     * @throws SQLException si ocurre un error al acceder a los datos del {@link ResultSet}
     */
    @Override
    public Evento mapRow(ResultSet rs, int rowNum) throws SQLException {
        Evento ev = new Evento();

        ev.setId_Evento(rs.getInt("id_evento"));
        ev.setNo_edicion(rs.getInt("no_edicion"));

        Date f = rs.getDate("fecha");
        ev.setFecha(f != null ? f.toLocalDate() : null);

        return ev;
    }
}
