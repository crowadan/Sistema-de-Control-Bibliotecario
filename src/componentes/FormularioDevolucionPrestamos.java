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
package componentes;

import controlador.ControladorLibros;
import controlador.ControladorPrestamos;
import controlador.ControladorUsuarios;
import modelo.Prestamo;
import modelo.Libro;
import modelo.Usuario;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

// Clase que proporciona un formulario contenido en un Panel, el cual, muestra con ComboBox con los prestamos registrados en el sistema.
// Mediante el uso de controladores realiza la logica de la devolucion
// Implementa ActionListener para el manejo de los eventos del boton devolver
public class FormularioDevolucionPrestamos extends JPanel implements ActionListener {
    //Atributos
    private ControladorPrestamos controlador;
    private ControladorLibros controladorLibros;
    private ControladorUsuarios controladorUsuarios;
    private JLabel lblSubtitulo, lblPrestamo;
    private JComboBox cmbPrestamos;
    private JButton btnDevolver;
    private TablaPrestamos tabla;
    public FormularioDevolucionPrestamos(TablaPrestamos tabla) {
        this.tabla = tabla;
        crearFormulario();
    }

    // Metodo para crear el formulario e inicializar sus componentes
    public void crearFormulario() {
        // Elementos generales
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(7, 5, 7, 5);

        // Apartado de configuracion del subtitulo
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        lblSubtitulo = new JLabel("Devolucion de Préstamos", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblSubtitulo.setForeground(new Color(25, 60, 115));
        add(lblSubtitulo, c);

        // Etiqueta para localizar el prestamo
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 1;
        lblPrestamo = new JLabel("Préstamo:");
        add(lblPrestamo, c);

        // Combo que contiene los prestamos
        c.gridx = 1;
        c.gridy = 1;
        cmbPrestamos = new JComboBox<>();
        cargarComboPrestamos(); // Metodo que sirve para cargar los prestamos en el combo
        add(cmbPrestamos, c);

        // Configuracion del boton Devolver
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        btnDevolver = new JButton("Devolver");
        btnDevolver.setBackground(new Color(25, 120, 80));
        btnDevolver.setForeground(Color.WHITE);
        btnDevolver.setFocusPainted(false);
        btnDevolver.setBorderPainted(false);
        btnDevolver.setBorder(new EmptyBorder(10, 22, 10, 22));
        btnDevolver.setOpaque(true);
        btnDevolver.addActionListener(this);
        add(btnDevolver, c);
    }

    // Metodo cuya funcion es cargar los prestamos del ControladorPrestamos en el ComboBox de Prestamos.
    public void cargarComboPrestamos() {
        // Metodo para vaciar el combo
        cmbPrestamos.removeAllItems();
        for (Prestamo p: ControladorPrestamos.getPrestamos()) {
            // Sentencia para filtra unicamente los Prestamos que se encuentran activos
            if (p.getEstado().equals(Prestamo.ACTIVO)) {
                cmbPrestamos.addItem(p.getIdPrestamo() + " | " + p.getNombreUsuario() + " | " + p.getTituloLibro());
            }
        }
    }

    // Vuelve a cargar los datos en la tabla una vez que se indique una devolucion (para ver la actualizacion)
    private void refrescarTabla() {
        tabla.getModelo().setRowCount(0);
        for (Prestamo p : ControladorPrestamos.getPrestamos()) {
            tabla.agregarFila(p);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Si se presiona el boton Devolver:
        if(e.getSource() == btnDevolver) {
            // Si no se encuentran Prestamos activos se cancela el metodo y se lanza un mensaje
            if (cmbPrestamos.getItemCount() == 0) {
                JOptionPane.showMessageDialog(null, "No hay préstamos activos para devolver.", "Error", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            // Recuperar el toString del prestamo seleccionado
            String seleccionado = (String) cmbPrestamos.getSelectedItem();
            //Split para obtener el ID del Prestamo
            String idPrestamo = seleccionado.split(" \\| ")[0].trim();

            // Buscar el préstamo en el ArrayList por su ID
            int indice = -1; // El indice es para saber si se encontro
            for (int i = 0; i < ControladorPrestamos.getPrestamos().size(); i++) {
                if (ControladorPrestamos.getPrestamos().get(i).getIdPrestamo().equals(idPrestamo)) {
                    indice = i; // Si se encuentra se actializa el indice, si no se queda en -1
                    break;
                }
            }

            // En caso de no encontrarse se lanza un mensaje
            if (indice == -1) {
                JOptionPane.showMessageDialog(null, "No se encontró el préstamo seleccionado.");
                return;
            }

            // Se recupera el prestamo segun el indice encontrado
            Prestamo prestamo = ControladorPrestamos.getPrestamos().get(indice);

            // Busca el libro y el usuario relacionados para restaurar su estado
            Libro libro = null;
            for (Libro l : ControladorLibros.getLibros()) {
                // Condicion para encontrar el Libro mediante el ID contenido en el prestamo
                if (l.getIdLibro().equals(prestamo.getIdLibro())) {
                    libro = l;
                    break;
                }
            }

            Usuario usuario = null;
            for (Usuario u : ControladorUsuarios.getUsuarios()) {
                // Condicion para encontrar el usuario mediante el ID contenido en el prestamo
                if (u.getId().equals(prestamo.getIdUsuario())) {
                    usuario = u;
                    break;
                }
            }

            // Actualizar el estado del préstamo
            prestamo.setEstado(Prestamo.DEVUELTO);
            prestamo.setFechaDevolucionReal(LocalDate.now()); // Metodo para sacar la fecha segun el dia de entrega

            // Restaurar disponible del libro y préstamos activos del usuario
            if (libro != null) {
                libro.devolver(); // El metodo suma 1 en la disponibilidad del libro
            }
            if (usuario != null) {
                usuario.devolverPrestamo(); // El metodo le disminuye los prestamos activos al usuario
            }

            // Refrescar la tabla con el estado actualizado
            refrescarTabla();

            // Refrescar el combo para que desaparezca el préstamo devuelto
            cargarComboPrestamos();

            JOptionPane.showMessageDialog(null, "¡Devolución registrada exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
