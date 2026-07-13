package com.example.practica08_joinforce.controller;

import com.example.practica08_joinforce.model.Cuidador;
import com.example.practica08_joinforce.service.CuidadorServicio;
import jakarta.annotation.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la entidad {@link Cuidador}.
 *
 * <p>Expone los endpoints HTTP que permiten realizar operaciones CRUD
 * (Crear, Leer, Actualizar y Eliminar) sobre los cuidadores registrados
 * en el sistema JoinForce.</p>
 *
 * <p>Utiliza el servicio {@link CuidadorServicio} para delegar la lógica
 * de negocio y acceder a los datos mediante la capa de repositorios.</p>
 *
 * <p>Los endpoints están mapeados bajo la ruta base <strong>/postgresApp</strong>.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
@RestController
@RequestMapping("/postgresApp")
public class CuidadorController {

    /** Servicio encargado de la gestión de cuidadores. */
    @Resource
    CuidadorServicio cuidadorSer;

    /**
     * Obtiene la lista completa de cuidadores registrados.
     *
     * @return lista de objetos {@link Cuidador}
     */
    @GetMapping("/cuidador")
    public List<Cuidador> getCuidadores() {
        return cuidadorSer.findAll();
    }

    /**
     * Obtiene la información de un cuidador específico por su identificador.
     *
     * @param id identificador del cuidador
     * @return lista con el cuidador encontrado (o vacía si no existe)
     */
    @GetMapping("/cuidador/{id}")
    public List<Cuidador> getCuidadorById(@PathVariable int id) {
        return cuidadorSer.findId(id);
    }

    /**
     * Crea un nuevo cuidador en el sistema.
     *
     * @param c objeto {@link Cuidador} con los datos del nuevo cuidador
     * @return respuesta con código HTTP 201 (Created) al insertar correctamente
     */
    @PostMapping("/cuidador")
    public ResponseEntity<Void> create(@RequestBody Cuidador c) {
        cuidadorSer.insertCuidador(c);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Actualiza la información de un cuidador existente.
     *
     * @param id identificador del cuidador a actualizar
     * @param c objeto {@link Cuidador} con los nuevos valores
     * @return respuesta con código HTTP 204 (No Content) al actualizar correctamente
     */
    @PutMapping("/cuidador/{id}")
    public ResponseEntity<Void> update(@PathVariable int id, @RequestBody Cuidador c) {
        c.setId_Individuo(id);
        cuidadorSer.updateCuidador(c);
        return ResponseEntity.noContent().build();
    }

    /**
     * Elimina un cuidador del sistema según su identificador.
     *
     * @param id identificador del cuidador a eliminar
     * @return respuesta con código HTTP 204 (No Content) si se elimina correctamente,
     *         o 404 (Not Found) si no existe el cuidador
     */
    @DeleteMapping("/cuidador/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        int rows = cuidadorSer.deleteCuidadorById(id);
        if (rows == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
