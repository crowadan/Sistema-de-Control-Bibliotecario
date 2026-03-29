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
// Clase del Modelo Libro que nos premite la creacion de objetos Libro
public class Libro {
    // Atributos de la clase
    private String idLibro, titulo, autor, genero, editorial;
    private int edicion, cantidad, disponibles;

    // Contructor para el registro de libros desde el formulario
    public Libro(String idLibro, String titulo, String autor, String genero, int edicion, String editorial, int cantidad) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.edicion = edicion;
        this.editorial = editorial;
        this.cantidad = cantidad;
        this.disponibles = cantidad;
    }

    // Constructor para la carga de Libros desde el archivo
    public Libro(String idLibro, String titulo, String autor, String genero, int edicion, String editorial, int cantidad, int disponibles) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.edicion = edicion;
        this.editorial = editorial;
        this.cantidad = cantidad;
        this.disponibles = disponibles;
    }

    // Metodo para actualizar la cantidad actual de libros
    public void actCantidad(int cantidadNva) {
        this.cantidad += cantidadNva;
    }
    
    // Metodo que sirve para disminuir el numero de libros disponibles
    public boolean prestar() {
        if (disponibles > 0) {
            disponibles--;
            return true;
        }
        return false;
    }
    
    // Metodo que sirve para aumentar la cantidad de libros disponibles a como se vayan entregando
    public boolean devolver() {
        if (disponibles < cantidad) {
            disponibles++;
            return true;
        }
        return false;
    }
    
    // Getters y Setters
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(String idLibro) {
        this.idLibro = idLibro;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDisponibles() {
        return disponibles;
    }

    public void setDisponibles(int disponibles) {
        this.disponibles = disponibles;
    }
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getEdicion() {
        return edicion;
    }

    public void setEdicion(int edicion) {
        this.edicion = edicion;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }
    
    @Override
    public String toString() {
        return idLibro + "|" +  titulo + "|" + autor + "|" + genero + "|" + edicion + "|" + editorial + "|" + cantidad + "|" + disponibles;
    }
}
