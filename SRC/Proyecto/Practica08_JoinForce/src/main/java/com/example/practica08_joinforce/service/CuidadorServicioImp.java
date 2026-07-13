package com.example.practica08_joinforce.service;

import com.example.practica08_joinforce.model.Cuidador;
import com.example.practica08_joinforce.repo.CuidadorRepositorio;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación del servicio {@link CuidadorServicio} para la entidad {@link Cuidador}.
 *
 * <p>Esta clase actúa como capa intermedia entre el controlador y el repositorio,
 * gestionando la lógica de negocio relacionada con los cuidadores dentro del
 * sistema JoinForce.</p>
 *
 * <p>Está anotada con {@code @Service} para permitir su detección automática
 * por el contenedor de Spring y su inyección en los controladores.</p>
 *
 * <p>Utiliza el repositorio {@link CuidadorRepositorio} para ejecutar
 * las operaciones CRUD sobre la base de datos.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
@Service
public class CuidadorServicioImp implements CuidadorServicio {

    /** Repositorio encargado del acceso a datos de cuidadores. */
    @Resource
    CuidadorRepositorio cuidadorRep;

    /**
     * Obtiene la lista completa de cuidadores registrados.
     *
     * @return una lista con todos los cuidadores almacenados
     */
    @Override
    public List<Cuidador> findAll() {
        return cuidadorRep.findAll();
    }

    /**
     * Busca cuidadores según su identificador único.
     *
     * @param id identificador del cuidador a buscar
     * @return una lista con el cuidador encontrado (o vacía si no existe)
     */
    @Override
    public List<Cuidador> findId(int id) {
        return cuidadorRep.findId(id);
    }

    /**
     * Inserta un nuevo cuidador en la base de datos.
     *
     * @param c objeto {@link Cuidador} a insertar
     */
    @Override
    public void insertCuidador(Cuidador c) {
        cuidadorRep.insertCuidador(c);
    }

    /**
     * Actualiza los datos de un cuidador existente.
     *
     * @param c objeto {@link Cuidador} con la información actualizada
     */
    @Override
    public void updateCuidador(Cuidador c) {
        cuidadorRep.updateCuidador(c);
    }

    /**
     * Elimina un cuidador del sistema según su identificador.
     *
     * @param id identificador del cuidador a eliminar
     * @return número de registros eliminados
     */
    @Override
    public int deleteCuidadorById(int id) {
        return cuidadorRep.deleteCuidadorById(id);
    }
}
