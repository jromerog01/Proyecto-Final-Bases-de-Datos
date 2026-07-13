package com.example.practica08_joinforce.model;

import java.time.LocalDate;

/**
 * Representa un evento dentro del sistema JoinForce.
 *
 * <p>La clase {@code Evento} modela la información básica de un evento,
 * incluyendo su identificador, número de edición y fecha.
 * Es utilizada en la capa de modelo para mapear los datos provenientes
 * de la base de datos o para intercambiar información entre las capas
 * de la aplicación (controlador, servicio y repositorio).</p>
 *
 * @author Jesus Romero
 */
public class Evento {

    /** Identificador único del evento. */
    private Integer id_Evento;

    /** Número de edición del evento. */
    private Integer no_edicion;

    /** Fecha en la que se realiza el evento. */
    private LocalDate fecha;

    /**
     * Crea un nuevo objeto {@code Evento} con todos sus atributos especificados.
     *
     * @param id_Evento identificador único del evento
     * @param no_edicion número de edición del evento
     * @param fecha fecha en que se lleva a cabo el evento
     */
    public Evento(Integer id_Evento, Integer no_edicion, LocalDate fecha) {
        this.id_Evento = id_Evento;
        this.no_edicion = no_edicion;
        this.fecha = fecha;
    }

    /**
     * Constructor vacío para frameworks que requieren instanciación sin argumentos
     * (por ejemplo, Spring Boot o JPA).
     */
    public Evento() {
    }

    /**
     * Obtiene el identificador único del evento.
     *
     * @return el identificador del evento
     */
    public Integer getId_Evento() {
        return id_Evento;
    }

    /**
     * Establece el identificador único del evento.
     *
     * @param id_Evento nuevo identificador del evento
     */
    public void setId_Evento(Integer id_Evento) {
        this.id_Evento = id_Evento;
    }

    /**
     * Obtiene el número de edición del evento.
     *
     * @return el número de edición
     */
    public Integer getNo_edicion() {
        return no_edicion;
    }

    /**
     * Establece el número de edición del evento.
     *
     * @param no_edicion nuevo número de edición
     */
    public void setNo_edicion(Integer no_edicion) {
        this.no_edicion = no_edicion;
    }

    /**
     * Obtiene la fecha en la que se realiza el evento.
     *
     * @return la fecha del evento
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Establece la fecha en la que se realiza el evento.
     *
     * @param fecha nueva fecha del evento
     */
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    /**
     * Devuelve una representación en cadena del objeto {@code Evento}.
     *
     * @return cadena con el formato:
     *         {@code Evento{id=..., noEdicion=..., fecha=...}}
     */
    @Override
    public String toString() {
        return "Evento{id=" + id_Evento + ", noEdicion=" + no_edicion + ", fecha=" + fecha + "}";
    }
}
