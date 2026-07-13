package com.example.practica08_joinforce.service;

import com.example.practica08_joinforce.model.Cuidador;
import java.util.List;

/**
 * Interfaz del servicio para la entidad {@link Cuidador}.
 *
 * <p>Define las operaciones de negocio relacionadas con los cuidadores
 * dentro del sistema JoinForce. Las implementaciones de esta interfaz
 * actúan como intermediarias entre los controladores y los repositorios,
 * aplicando la lógica de negocio necesaria antes de acceder a la base de datos.</p>
 *
 * <p>Incluye métodos para realizar las operaciones CRUD:
 * Crear, Leer, Actualizar y Eliminar cuidadores.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
public interface CuidadorServicio {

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
     * Inserta un nuevo cuidador en el sistema.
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
     * Elimina un cuidador del sistema según su identificador.
     *
     * @param id identificador del cuidador a eliminar
     * @return número de registros eliminados
     */
    int deleteCuidadorById(int id);
}
