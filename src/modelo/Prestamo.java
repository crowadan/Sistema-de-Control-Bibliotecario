/*
SISTEMA DE CONTROL BIBLIOTECARIO
Desarrollado por:
    - Crow Sosa Jesus Adan
Materia: Tópicos Avanzados de Programación
Unidad: Interfaces Gráficas con Swing
IDE: IntelliJ
Lenguaje: Java
Nivel: Ingeniería en Sistemas Computacionales
 */
package modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Clase del Modelo Prestamo que nos premite la creacion de objetos Prestamo
public class Prestamo {
    public static final String ACTIVO = "Activo";
    public static final String DEVUELTO = "Devuelto";

    // Formato de la fecha
    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    // Atributos
    private String idPrestamo, idUsuario, idLibro, nombreUsuario, tituloLibro, estado;
    private LocalDate fechaPrestamo, fechaDevolucion, fechaDevolucionReal;
    
    // Contructor para crear prestamos desde la interfaz
    public Prestamo(String idPrestamo, String idUsuario, String idLibro, String nombreUsuario, String tituloLibro) {
        this.idPrestamo = idPrestamo;
        this.idUsuario = idUsuario;
        this.idLibro = idLibro;
        this.nombreUsuario = nombreUsuario;
        this.tituloLibro = tituloLibro;
        fechaPrestamo = LocalDate.now();
        fechaDevolucion = LocalDate.now().plusDays(14);
        fechaDevolucionReal = null;
        estado = ACTIVO;
    }
    
    // Constructor para poder cargar los datos desde el archivo
    public Prestamo(String idPrestamo, String idUsuario, String idLibro, String nombreUsuario, String tituloLibro, String estado, String fechaPrestamo, String fechaDevolucion, String fechaDevolucionReal) {
        this.idPrestamo = idPrestamo;
        this.idUsuario = idUsuario;
        this.idLibro = idLibro;
        this.nombreUsuario = nombreUsuario;
        this.tituloLibro = tituloLibro;
        this.estado = estado;
        this.fechaPrestamo = LocalDate.parse(fechaPrestamo, FORMATO_FECHA);
        this.fechaDevolucion = LocalDate.parse(fechaDevolucion, FORMATO_FECHA);
        if(fechaDevolucionReal.equals("N/A")) {
            this.fechaDevolucionReal = null;
        } else {
            this.fechaDevolucionReal = LocalDate.parse(fechaDevolucionReal, FORMATO_FECHA);
        }
    }

    // Metodos Getters y Setters
    public String getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(String idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(String idLibro) {
        this.idLibro = idLibro;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    public void setTituloLibro(String tituloLibro) {
        this.tituloLibro = tituloLibro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }
    
    public void setFechaDevolucionReal(LocalDate fechaDevolucionReal) {
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    // Metodos para obtener las fechas en Cadenas String: 
    public String getFechaPrestamoString() { 
        return fechaPrestamo.format(FORMATO_FECHA); 
    }
        
    public String getFechaDevolucionString() { 
        return fechaDevolucion.format(FORMATO_FECHA); 
    }
    
    public String getFechaDevolucionRealString() {
        if(fechaDevolucionReal != null) {
            return fechaDevolucionReal.format(FORMATO_FECHA);
        } else {
            return "N/A";
        }
    }

    // Metodo toString 
    @Override
    public String toString() {
        return idPrestamo + "|" + idUsuario + "|" + idLibro + "|" +
               nombreUsuario + "|" + tituloLibro + "|" +
               getFechaPrestamoString() + "|" + getFechaDevolucionString() + "|" +
               getFechaDevolucionRealString() + "|" + estado;
    }
}
