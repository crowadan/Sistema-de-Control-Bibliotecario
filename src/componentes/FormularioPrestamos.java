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
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import modelo.Libro;
import modelo.Usuario;

// Clase que actua como un Panel Componente que proporciona una interfaz para el registro de prestamos
public class FormularioPrestamos extends JPanel {
    // Atributos del formulario
    private ControladorPrestamos controlador;
    private JLabel lblSubtitulo, lblIdPrestamo, lblUsuario, lblLibro;
    private JTextField idPrestamoTF;           // solo lectura, generado automáticamente
    private JComboBox<String> comboUsuarios, comboLibros;
    private JButton btnRegistrar;
    private TablaPrestamos tablaPrestamos;

    public FormularioPrestamos(TablaPrestamos tablaPrestamos) {
        this.tablaPrestamos = tablaPrestamos;
        crearFormulario();
        controlador = new ControladorPrestamos(this, tablaPrestamos);
    }

    // Metodo principal que crea la interfaz del prestamo
    public void crearFormulario() {
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(7, 5, 7, 5);

        // Apartado del subtitulo
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        lblSubtitulo = new JLabel("Registro de Préstamos", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblSubtitulo.setForeground(new Color(25, 60, 115));
        add(lblSubtitulo, c);

        // Apartado del ID del prestamo (no modificable)
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 1;
        lblIdPrestamo = new JLabel("ID del préstamo:");
        add(lblIdPrestamo, c);

        c.gridx = 1;
        c.gridy = 1;
        idPrestamoTF = new JTextField(generarIdPrestamo());
        idPrestamoTF.setEditable(false);
        idPrestamoTF.setForeground(Color.GRAY);
        idPrestamoTF.setBackground(new Color(240, 240, 240));
        add(idPrestamoTF, c);

        // Apartado del ComboBox con los usuarios disponibles
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 1;
        lblUsuario = new JLabel("Usuario:");
        add(lblUsuario, c);

        c.gridx = 1;
        c.gridy = 2;
        comboUsuarios = new JComboBox<>();
        cargarComboUsuarios();
        add(comboUsuarios, c);

        // Apartado del ComboBox con los libros disponibles
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 1;
        lblLibro = new JLabel("Libro:");
        add(lblLibro, c);

        c.gridx = 1;
        c.gridy = 3;
        comboLibros = new JComboBox<>();
        cargarComboLibros();
        add(comboLibros, c);

        // Apartado del boton de registrar
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 2;
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBackground(new Color(25, 120, 80));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setBorderPainted(false);
        btnRegistrar.setBorder(new EmptyBorder(10, 22, 10, 22));
        btnRegistrar.setOpaque(true);
        add(btnRegistrar, c);
    }

    // Metodo que accede al controlador de Usuarios para cargar el arreglo de los mismos en el ComboBox
    public void cargarComboUsuarios() {
        comboUsuarios.removeAllItems();
        for (Usuario u : ControladorUsuarios.getUsuarios()) {
            comboUsuarios.addItem(u.getId() + " - " + u.getNombre() + " " + u.getApellido());
        }
    }

    // Metodo que accede al controlador de Libros para cargar el arreglo de los mismos en el ComboBox
    public void cargarComboLibros() {
        comboLibros.removeAllItems();
        for (Libro l : ControladorLibros.getLibros()) {
            if (l.getDisponibles() > 0) {
                comboLibros.addItem(l.getIdLibro() + " - " + l.getTitulo() + " (Disp: " + l.getDisponibles() + ")");
            }
        }
    }

    // Metodo que genera automaticamente los ID de los prestamos
    public String generarIdPrestamo() {
        int siguiente = ControladorPrestamos.getPrestamos().size() + 1;
        return String.format("P%03d", siguiente);
    }

    // Metodo que le permite mediante el Controlador buscar el usuario por ID
    public Usuario buscarUsuarioPorId(String id) {
        for (Usuario u : ControladorUsuarios.getUsuarios()) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    // Metodo que le permite mediante el Controlador buscar el libro por ID
    public Libro buscarLibroPorId(String id) {
        for (Libro l : ControladorLibros.getLibros()) {
            if (l.getIdLibro().equals(id)) {
                return l;
            }
        }
        return null;
    }

    // Metodo para ir actualizando el id de ,os prestamos de forma incremental
    public void actualizarIdPrestamo() {
    idPrestamoTF.setText(generarIdPrestamo());
}

    // Metodos Getters y Setters
    public ControladorPrestamos getControlador() {
        return controlador;
    }

    public void setControlador(ControladorPrestamos controlador) {
        this.controlador = controlador;
    }

    public JLabel getLblSubtitulo() {
        return lblSubtitulo;
    }

    public void setLblSubtitulo(JLabel lblSubtitulo) {
        this.lblSubtitulo = lblSubtitulo;
    }

    public JLabel getLblIdPrestamo() {
        return lblIdPrestamo;
    }

    public void setLblIdPrestamo(JLabel lblIdPrestamo) {
        this.lblIdPrestamo = lblIdPrestamo;
    }

    public JLabel getLblUsuario() {
        return lblUsuario;
    }

    public void setLblUsuario(JLabel lblUsuario) {
        this.lblUsuario = lblUsuario;
    }

    public JLabel getLblLibro() {
        return lblLibro;
    }

    public void setLblLibro(JLabel lblLibro) {
        this.lblLibro = lblLibro;
    }

    public JTextField getIdPrestamoTF() {
        return idPrestamoTF;
    }

    public void setIdPrestamoTF(JTextField idPrestamoTF) {
        this.idPrestamoTF = idPrestamoTF;
    }

    public JComboBox<String> getComboUsuarios() {
        return comboUsuarios;
    }

    public void setComboUsuarios(JComboBox<String> comboUsuarios) {
        this.comboUsuarios = comboUsuarios;
    }

    public JComboBox<String> getComboLibros() {
        return comboLibros;
    }

    public void setComboLibros(JComboBox<String> comboLibros) {
        this.comboLibros = comboLibros;
    }

    public JButton getBtnRegistrar() {
        return btnRegistrar;
    }

    public void setBtnRegistrar(JButton btnRegistrar) {
        this.btnRegistrar = btnRegistrar;
    }

    public TablaPrestamos getTablaPrestamos() {
        return tablaPrestamos;
    }

    public void setTablaPrestamos(TablaPrestamos tablaPrestamos) {
        this.tablaPrestamos = tablaPrestamos;
    }
}
