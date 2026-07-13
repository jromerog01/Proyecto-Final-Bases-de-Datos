package com.example.practica08_joinforce.mapper;

import com.example.practica08_joinforce.model.Cuidador;
import org.springframework.jdbc.core.RowMapper;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Implementación de {@link RowMapper} para la entidad {@link Cuidador}.
 *
 * <p>Esta clase se encarga de mapear los registros obtenidos de la tabla
 * <strong>Cuidador</strong> en la base de datos hacia objetos de tipo
 * {@link Cuidador}. Es utilizada por el repositorio para transformar
 * automáticamente los resultados de las consultas SQL en instancias del modelo.</p>
 *
 * <p>Convierte adecuadamente los tipos SQL a tipos Java, por ejemplo,
 * {@code java.sql.Date} a {@code java.time.LocalDate}.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
public class CuidadorRowMapper implements RowMapper<Cuidador> {

    /**
     * Mapea una fila del {@link ResultSet} a un objeto {@link Cuidador}.
     *
     * @param rs objeto {@link ResultSet} que contiene los datos de la fila actual
     * @param rowNum número de fila actual en el resultado
     * @return una instancia de {@link Cuidador} con los valores mapeados desde la base de datos
     * @throws SQLException si ocurre un error al acceder a los datos del {@link ResultSet}
     */
    @Override
    public Cuidador mapRow(ResultSet rs, int rowNum) throws SQLException {
        Cuidador c = new Cuidador();
        c.setId_Individuo(rs.getInt("id_individuo"));
        c.setNombre(rs.getString("nombre"));
        c.setApellido_Paterno(rs.getString("apellido_paterno"));
        c.setApellido_Materno(rs.getString("apellido_materno"));

        Date fn = rs.getDate("fecha_nacimiento");
        c.setFecha_Nacimiento(fn != null ? fn.toLocalDate() : null);

        c.setSexo(rs.getString("sexo"));
        c.setCiudad(rs.getString("ciudad"));
        c.setCalle(rs.getString("calle"));
        c.setColonia(rs.getString("colonia"));
        c.setCodigo_Postal(rs.getString("codigo_postal"));
        c.setNo_Interior(rs.getString("no_interior"));
        c.setNo_Exterior(rs.getString("no_exterior"));
        c.setHorario(rs.getString("horario"));
        c.setLocacion(rs.getString("locacion"));
        c.setSalario(rs.getDouble("salario"));

        return c;
    }
}
