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
package controlador;

import componentes.FormularioLibros;
import componentes.TablaLibros;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import modelo.Libro;

// Controlador que permite la gestion de los Libros en el ArrayList.
public class ControladorLibros implements ActionListener {

    // Atributos
    private static ArrayList<Libro> libros = new ArrayList<>();
    private FormularioLibros formulario;
    private TablaLibros tablaLibros;

    // Contructor para la conexion con el Formulario de Libros
    public ControladorLibros(FormularioLibros formulario, TablaLibros tablaLibros) {
        this.formulario = formulario;
        this.tablaLibros = tablaLibros;
        formulario.getBotonRegistrar().addActionListener(this);
        cargarTabla();
    }

    // Constructor para la conexion con la Tabla de Libros
    public ControladorLibros(JPanel tabla, TablaLibros tablaLibros) {
        this.tablaLibros = tablaLibros;
        cargarTabla();
    }

    // Metodo para cargar los valores del ArrayList en la tabla
    public void cargarTabla() {
        tablaLibros.getModelo().setRowCount(0); // limpia filas anteriores
        for (Libro l : libros) {
            tablaLibros.agregarFila(l);
        }
    }

    // Metodos para el control del ArrayList
    // Para agregar un libro nuevo
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    // Metodo para obtener acceso al arreglo
    public static ArrayList<Libro> getLibros() {
        return libros;
    }

    // Metodo que sirve para la modificacion de un libro
    public static void modificarLibro(int indice, Libro libroActualizado) {
        libros.set(indice, libroActualizado);
    }

    // Metodo para eliminar un libro del arreglo
    public static void eliminarLibro(int indice) {
        libros.remove(indice);
    }

    // Metodo para validar que los ID's no se repitan
    public static boolean existeIdLibro(String id) {
        for (Libro l : libros) {
            if (l.getIdLibro().equals(id)) {
                return true; // Si el ID existe retorna verdadero
            }
        }
        return false; // Si no existe retorna falso
    }

    // Escuchador para el formulario
    @Override
    public void actionPerformed(ActionEvent e) {
        // Validacion de que los campos no esten vacios
        if (formulario.getIdLibro().equals("Numero de Identificacion") || formulario.getTitulo().isEmpty() || formulario.getEdicionTF().equals("") || formulario.getCantidadTF().equals("")) {
            JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos.");
            return;
        }

        // Validacion de que el ID no este repetido
        if(existeIdLibro(formulario.getIdLibro())) {
            JOptionPane.showMessageDialog(null,
                    "Ya existe un libro con el ID [" + formulario.getIdLibro() + "].", "ID duplicado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Si las validaciones se cumplen, se recuperan los datos ingresados en los campos y se crea un nuevo objeto Libro
        Libro libro = new Libro(
                formulario.getIdLibro(),
                formulario.getTitulo(),
                formulario.getAutor(),
                formulario.getGenero(),
                formulario.getEdicion(),
                formulario.getEditorial(),
                formulario.getCantidad()
        );

        // Se agrega el nuevo Libro en el Array
        agregarLibro(libro);
        tablaLibros.agregarFila(libro);

        // Si todo sale bien se lanza un mensaje
        JOptionPane.showMessageDialog(null, "Libro Registrado con Exito!", "Exito", JOptionPane.INFORMATION_MESSAGE);
    }
}
