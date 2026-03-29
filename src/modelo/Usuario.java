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
// Clase del Modelo Usuario que nos premite la creacion de objetos Usuario
public class Usuario {
    // Atributos
    private String id, nombre, apellido, correo, telefono, tipo;
    private int prestamosActivos;
    
    // Constructor
    public Usuario() {
        this.id = "Prueba";
        this.nombre = "Prueba";
        this.apellido = "Prueba";
        this.correo = "Prueba";
        this.telefono = "Prueba";
        this.tipo = "Prueba";
        this.prestamosActivos = 100;
    }

    // Constructor para la carga de Usuarios desde el archivo
    public Usuario(String id, String nombre, String apellido, String correo, String telefono, String tipo, int prestamosActivos) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.tipo = tipo;
        this.prestamosActivos = prestamosActivos;
    }
    
    // Metodo para agregarle prestamo
    public void nuevoPrestamo() {
        prestamosActivos++;
    }
    
    //Metodo para devolucion (quitar prestamos)
    public void devolverPrestamo() {
        if(prestamosActivos > 0) {
            prestamosActivos--;
        } 
    }
    
    // Metodos Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPrestamosActivos() {
        return prestamosActivos;
    }

    public void setPrestamosActivos(int prestamosActivos) {
        this.prestamosActivos = prestamosActivos;
    }
    
    // Metodo toString
    @Override
    public String toString() {
        return id + "|" + nombre + "|" + apellido + "|" + correo + "|" + telefono + "|" + tipo + "|" + prestamosActivos;
    }
}
