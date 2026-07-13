package com.example.practica08_joinforce.model;

import java.time.LocalDate;

/**
 * Representa un cuidador dentro del sistema JoinForce.
 *
 * <p>La clase {@code Cuidador} modela la información personal, laboral y de ubicación
 * de los cuidadores registrados en el sistema. Incluye datos como nombre completo,
 * dirección, horario laboral, salario y otros atributos relevantes para la gestión
 * de personal dentro de los eventos del proyecto JoinForce.</p>
 *
 * @author Jesus Romero
 * @version 1.0
 * @since 2025-11-10
 */
public class Cuidador {

    /** Identificador único del cuidador. */
    private Integer id_Individuo;

    /** Nombre del cuidador. */
    private String nombre;

    /** Apellido paterno del cuidador. */
    private String apellido_Paterno;

    /** Apellido materno del cuidador. */
    private String apellido_Materno;

    /** Fecha de nacimiento del cuidador. */
    private LocalDate fecha_Nacimiento;

    /** Sexo del cuidador. */
    private String sexo;

    /** Ciudad de residencia del cuidador. */
    private String ciudad;

    /** Calle donde reside el cuidador. */
    private String calle;

    /** Colonia de residencia del cuidador. */
    private String colonia;

    /** Código postal del domicilio del cuidador. */
    private String codigo_Postal;

    /** Número interior del domicilio, si aplica. */
    private String no_Interior;

    /** Número exterior del domicilio. */
    private String no_Exterior;

    /** Horario laboral del cuidador. */
    private String horario;

    /** Locación o sede donde trabaja el cuidador. */
    private String locacion;

    /** Salario asignado al cuidador. */
    private double salario;

    /** @return el identificador del cuidador */
    public Integer getId_Individuo() { return id_Individuo; }

    /** @param id_Individuo nuevo identificador del cuidador */
    public void setId_Individuo(Integer id_Individuo) { this.id_Individuo = id_Individuo; }

    /** @return el nombre del cuidador */
    public String getNombre() { return nombre; }

    /** @param nombre nuevo nombre del cuidador */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** @return el apellido paterno del cuidador */
    public String getApellido_Paterno() { return apellido_Paterno; }

    /** @param apellido_Paterno nuevo apellido paterno */
    public void setApellido_Paterno(String apellido_Paterno) { this.apellido_Paterno = apellido_Paterno; }

    /** @return el apellido materno del cuidador */
    public String getApellido_Materno() { return apellido_Materno; }

    /** @param apellido_Materno nuevo apellido materno */
    public void setApellido_Materno(String apellido_Materno) { this.apellido_Materno = apellido_Materno; }

    /** @return la fecha de nacimiento del cuidador */
    public LocalDate getFecha_Nacimiento() { return fecha_Nacimiento; }

    /** @param fecha_Nacimiento nueva fecha de nacimiento */
    public void setFecha_Nacimiento(LocalDate fecha_Nacimiento) { this.fecha_Nacimiento = fecha_Nacimiento; }

    /** @return el sexo del cuidador */
    public String getSexo() { return sexo; }

    /** @param sexo nuevo sexo del cuidador */
    public void setSexo(String sexo) { this.sexo = sexo; }

    /** @return la ciudad de residencia */
    public String getCiudad() { return ciudad; }

    /** @param ciudad nueva ciudad de residencia */
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    /** @return la calle del domicilio */
    public String getCalle() { return calle; }

    /** @param calle nueva calle del domicilio */
    public void setCalle(String calle) { this.calle = calle; }

    /** @return la colonia de residencia */
    public String getColonia() { return colonia; }

    /** @param colonia nueva colonia de residencia */
    public void setColonia(String colonia) { this.colonia = colonia; }

    /** @return el código postal */
    public String getCodigo_Postal() { return codigo_Postal; }

    /** @param codigo_Postal nuevo código postal */
    public void setCodigo_Postal(String codigo_Postal) { this.codigo_Postal = codigo_Postal; }

    /** @return el número interior */
    public String getNo_Interior() { return no_Interior; }

    /** @param no_Interior nuevo número interior */
    public void setNo_Interior(String no_Interior) { this.no_Interior = no_Interior; }

    /** @return el número exterior */
    public String getNo_Exterior() { return no_Exterior; }

    /** @param no_Exterior nuevo número exterior */
    public void setNo_Exterior(String no_Exterior) { this.no_Exterior = no_Exterior; }

    /** @return el horario laboral */
    public String getHorario() { return horario; }

    /** @param horario nuevo horario laboral */
    public void setHorario(String horario) { this.horario = horario; }

    /** @return la locación o sede de trabajo */
    public String getLocacion() { return locacion; }

    /** @param locacion nueva locación o sede de trabajo */
    public void setLocacion(String locacion) { this.locacion = locacion; }

    /** @return el salario del cuidador */
    public double getSalario() { return salario; }

    /** @param salario nuevo salario del cuidador */
    public void setSalario(double salario) { this.salario = salario; }

    /**
     * Devuelve una representación en cadena del objeto {@code Cuidador}.
     *
     * @return cadena con los valores de todos los atributos del cuidador
     */
    @Override
    public String toString() {
        return "Cuidador{id_Individuo=" + id_Individuo +
                ", nombre='" + nombre + '\'' +
                ", apellido_Paterno='" + apellido_Paterno + '\'' +
                ", apellido_Materno='" + apellido_Materno + '\'' +
                ", fecha_Nacimiento=" + fecha_Nacimiento +
                ", sexo='" + sexo + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", calle='" + calle + '\'' +
                ", colonia='" + colonia + '\'' +
                ", codigo_Postal='" + codigo_Postal + '\'' +
                ", no_Interior='" + no_Interior + '\'' +
                ", no_Exterior='" + no_Exterior + '\'' +
                ", horario='" + horario + '\'' +
                ", locacion='" + locacion + '\'' +
                ", salario=" + salario +
                '}';
    }
}
