package com.example.practica08_joinforce.repo;

import com.example.practica08_joinforce.mapper.CuidadorRowMapper;
import com.example.practica08_joinforce.model.Cuidador;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementación del repositorio {@link CuidadorRepositorio} que utiliza
 * {@link NamedParameterJdbcTemplate} para interactuar con la base de datos.
 *
 * <p>Esta clase define las operaciones CRUD (Crear, Leer, Actualizar y Eliminar)
 * sobre la tabla <strong>Cuidador</strong> del sistema JoinForce, mapeando los
 * resultados mediante {@link CuidadorRowMapper}.</p>
 *
 * <p>Está anotada con {@code @Repository}, lo que permite su gestión e inyección
 * automática por el contenedor de Spring.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
@Repository
public class CuidadorRepositorioImp implements CuidadorRepositorio {

    /** Objeto de acceso a datos con soporte para parámetros con nombre. */
    private final NamedParameterJdbcTemplate template;

    /**
     * Constructor que inyecta el componente {@link NamedParameterJdbcTemplate}.
     *
     * @param template instancia del template JDBC con soporte para parámetros con nombre
     */
    public CuidadorRepositorioImp(NamedParameterJdbcTemplate template) {
        this.template = template;
    }

    /**
     * Recupera todos los cuidadores registrados en la base de datos.
     *
     * @return una lista con todos los objetos {@link Cuidador}
     */
    @Override
    public List<Cuidador> findAll() {
        final String sql = "SELECT * FROM Cuidador";
        return template.query(sql, new CuidadorRowMapper());
    }

    /**
     * Busca un cuidador por su identificador único.
     *
     * @param id identificador del cuidador a buscar
     * @return una lista con el cuidador encontrado (o vacía si no existe)
     */
    @Override
    public List<Cuidador> findId(int id) {
        final String sql = "SELECT * FROM Cuidador WHERE id_individuo = :id_individuo";
        Map<String, Object> params = new HashMap<>();
        params.put("id_individuo", id);
        return template.query(sql, params, new CuidadorRowMapper());
    }

    /**
     * Inserta un nuevo cuidador en la base de datos.
     *
     * @param c objeto {@link Cuidador} a insertar
     */
    @Override
    public void insertCuidador(Cuidador c) {
        final String sql = "INSERT INTO Cuidador (" +
                "id_individuo, nombre, apellido_paterno, apellido_materno, " +
                "fecha_nacimiento, sexo, ciudad, calle, colonia, codigo_postal, " +
                "no_interior, no_exterior, horario, locacion, salario) " +
                "VALUES (:id_individuo, :nombre, :apellido_paterno, :apellido_materno, " +
                ":fecha_nacimiento, :sexo, :ciudad, :calle, :colonia, :codigo_postal, " +
                ":no_interior, :no_exterior, :horario, :locacion, :salario)";

        SqlParameterSource param = new MapSqlParameterSource()
                .addValue("id_individuo", c.getId_Individuo())
                .addValue("nombre", c.getNombre())
                .addValue("apellido_paterno", c.getApellido_Paterno())
                .addValue("apellido_materno", c.getApellido_Materno())
                .addValue("fecha_nacimiento", c.getFecha_Nacimiento())
                .addValue("sexo", c.getSexo())
                .addValue("ciudad", c.getCiudad())
                .addValue("calle", c.getCalle())
                .addValue("colonia", c.getColonia())
                .addValue("codigo_postal", c.getCodigo_Postal())
                .addValue("no_interior", c.getNo_Interior())
                .addValue("no_exterior", c.getNo_Exterior())
                .addValue("horario", c.getHorario())
                .addValue("locacion", c.getLocacion())
                .addValue("salario", c.getSalario());
        template.update(sql, param);
    }

    /**
     * Actualiza la información de un cuidador existente.
     *
     * @param c objeto {@link Cuidador} con los nuevos valores
     */
    @Override
    public void updateCuidador(Cuidador c) {
        final String sql = "UPDATE Cuidador SET " +
                "nombre = :nombre, " +
                "apellido_paterno = :apellido_paterno, " +
                "apellido_materno = :apellido_materno, " +
                "fecha_nacimiento = :fecha_nacimiento, " +
                "sexo = :sexo, " +
                "ciudad = :ciudad, " +
                "calle = :calle, " +
                "colonia = :colonia, " +
                "codigo_postal = :codigo_postal, " +
                "no_interior = :no_interior, " +
                "no_exterior = :no_exterior, " +
                "horario = :horario, " +
                "locacion = :locacion, " +
                "salario = :salario " +
                "WHERE id_individuo = :id_individuo";

        SqlParameterSource param = new MapSqlParameterSource()
                .addValue("id_individuo", c.getId_Individuo())
                .addValue("nombre", c.getNombre())
                .addValue("apellido_paterno", c.getApellido_Paterno())
                .addValue("apellido_materno", c.getApellido_Materno())
                .addValue("fecha_nacimiento", c.getFecha_Nacimiento())
                .addValue("sexo", c.getSexo())
                .addValue("ciudad", c.getCiudad())
                .addValue("calle", c.getCalle())
                .addValue("colonia", c.getColonia())
                .addValue("codigo_postal", c.getCodigo_Postal())
                .addValue("no_interior", c.getNo_Interior())
                .addValue("no_exterior", c.getNo_Exterior())
                .addValue("horario", c.getHorario())
                .addValue("locacion", c.getLocacion())
                .addValue("salario", c.getSalario());
        template.update(sql, param);
    }

    /**
     * Elimina un cuidador según su identificador.
     *
     * @param id identificador del cuidador a eliminar
     * @return número de filas afectadas por la operación
     */
    @Override
    public int deleteCuidadorById(int id) {
        final String sql = "DELETE FROM Cuidador WHERE id_individuo = :id_individuo";
        Map<String, Object> params = new HashMap<>();
        params.put("id_individuo", id);
        return template.update(sql, params);
    }
}
