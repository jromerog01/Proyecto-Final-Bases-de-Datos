package com.example.practica08_joinforce.repo;

import com.example.practica08_joinforce.model.Cuidador;
import java.util.List;

/**
 * Interfaz del repositorio para la entidad {@link Cuidador}.
 *
 * <p>Define las operaciones de acceso y manipulación de datos relacionadas con
 * los cuidadores dentro del sistema JoinForce. Las implementaciones de esta
 * interfaz se encargan de interactuar con la base de datos para realizar las
 * operaciones CRUD (Crear, Leer, Actualizar y Eliminar).</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
public interface CuidadorRepositorio {

    /**
     * Obtiene la lista completa de cuidadores registrados.
     *
     * @return una lista con todos los cuidadores almacenados
     */
    List<Cuidador> findAll();

    /**
     * Busca cuidadores según su identificador único.
     *
     * @param id identificador del cuidador a buscar
     * @return una lista con el cuidador encontrado (o vacía si no existe)
     */
    List<Cuidador> findId(int id);

    /**
     * Inserta un nuevo cuidador en la base de datos.
     *
     * @param c objeto {@link Cuidador} a insertar
     */
    void insertCuidador(Cuidador c);

    /**
     * Actualiza los datos de un cuidador existente.
     *
     * @param c objeto {@link Cuidador} con la información actualizada
     */
    void updateCuidador(Cuidador c);

    /**
     * Elimina un cuidador de la base de datos según su identificador.
     *
     * @param id identificador del cuidador a eliminar
     * @return número de filas afectadas por la operación
     */
    int deleteCuidadorById(int id);
}
