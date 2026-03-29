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

import componentes.FormularioPrestamos;
import componentes.TablaPrestamos;
import modelo.Prestamo;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import modelo.Libro;
import modelo.Usuario;

// Controlador que permite la gestion de los Prestamos en el ArrayList.
public class ControladorPrestamos implements ActionListener {

    // Atributos
    private FormularioPrestamos formulario;
    private TablaPrestamos tablaPrestamos;
    private static ArrayList<Prestamo> prestamos = new ArrayList<>();

    // Contructor para la conexion con el Formulario de Prestamos
    public ControladorPrestamos(FormularioPrestamos formulario, TablaPrestamos tablaPrestamos) {
        this.formulario = formulario;
        this.tablaPrestamos = tablaPrestamos;
        formulario.getBtnRegistrar().addActionListener(this);
        cargarTabla();
    }

    // Constructor para la conexion con la Tabla de Prestamos
    public ControladorPrestamos(JPanel tabla, TablaPrestamos tablaPrestamos) {
        this.tablaPrestamos = tablaPrestamos;
        cargarTabla();
    }

    // Metodo para cargar los valores del ArrayList en la tabla
    public void cargarTabla() {
        tablaPrestamos.getModelo().setRowCount(0); // limpia filas anteriores
        for (Prestamo p : prestamos) {
            tablaPrestamos.agregarFila(p);
        }
    }

    // Metodos para el control del ArrayList
    // Para agregar un prestamo nuevo
    public static void agregarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    // Metodo para obtener acceso al arreglo
    public static ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }

    // Escuchador para el formulario
    @Override
    public void actionPerformed(ActionEvent e) {
        // Validacion de que los combo de Usuarios no este vacio
        if (formulario.getComboUsuarios().getItemCount() == 0) {
            JOptionPane.showMessageDialog(null, "No hay usuarios registrados.");
            return;
        }

        // Validacion de que el combo de Libros no este vacio
        if (formulario.getComboLibros().getItemCount() == 0) {
            JOptionPane.showMessageDialog(null, "No hay libros disponibles para préstamo.");
            return;
        }

        // Extraer el ID del texto seleccionado en cada combo (formato "ID - Nombre")
        String selUsuario = (String) formulario.getComboUsuarios().getSelectedItem();
        String selLibro = (String) formulario.getComboLibros().getSelectedItem();
        String idUsuario = selUsuario.split(" | ")[0].trim();
        String idLibro = selLibro.split(" | ")[0].trim();

        // Recuperar los objetos desde los ArrayLists
        Usuario usuario = formulario.buscarUsuarioPorId(idUsuario);
        Libro libro = formulario.buscarLibroPorId(idLibro);

        // Validar disponibilidad del libro
        if (libro.getDisponibles() == 0) {
            JOptionPane.showMessageDialog(null,
                    "El libro \"" + libro.getTitulo() + "\" ya no tiene ejemplares disponibles.");
            formulario.cargarComboLibros(); // refrescar el combo por si cambió el estado
            return;
        }

        // Si las validaciones se cumplen, se recuperan los datos ingresados en los campos y se crea un nuevo objeto Prestamo
        Prestamo prestamo = new Prestamo(
                formulario.getIdPrestamoTF().getText(),
                usuario.getId(),
                libro.getIdLibro(),
                usuario.getNombre() + " " + usuario.getApellido(),
                libro.getTitulo()
        );

        // Se agrega el nuevo Prestamo en el Array
        agregarPrestamo(prestamo);
        tablaPrestamos.agregarFila(prestamo);

        // Se le descueta uno a la disponibilidad de libros
        libro.prestar();

        // Se le suma un nuevo prestamo al usuario
        usuario.nuevoPrestamo();



        // Si todo sale bien, se lanza un mensaje
        JOptionPane.showMessageDialog(null,
                "¡Préstamo registrado exitosamente!",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);

        // Actualizar el ID para el próximo préstamo
        formulario.actualizarIdPrestamo();

        // Actualizar los libros disponibles (por si alguno llega a quedarse sin disponibles)
        formulario.cargarComboLibros();
    }
}
