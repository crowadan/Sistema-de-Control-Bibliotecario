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

import controlador.ControladorUsuarios;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

// Clase que actua como un Panel Componente que proporciona un formulario para el registro de Usuarios en el sistema
public class FormularioUsuarios extends JPanel {
    // Atributos
    private JLabel subtitulo, idUsuario, nombre, apellido, correo, telefono, tipo;
    private JTextField idUsuarioTF, nombreTF, apellidoTF, correoTF, tipoTF;
    private JEnteroField telefonoTF;
    private JButton registrar;
    private TablaUsuarios tablaUsuarios;
    private ControladorUsuarios controlador;
    public FormularioUsuarios(TablaUsuarios tablaUsuarios) {
        this.tablaUsuarios = tablaUsuarios;
        crearFormulario();
        controlador = new ControladorUsuarios(this, tablaUsuarios);
    }

    // Metodo para la creacion del formulario e inicilizacion de sus componentes
    public void crearFormulario() {
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        // Apartado del subtitulo
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.fill= GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(7,5,7,5);
        subtitulo = new JLabel("Registro de Usuarios", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        subtitulo.setForeground(new Color(44, 62, 80));
        add(subtitulo, c);
        
        // Apartado para el id del libro (Fila 1)
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 1;
        idUsuario= new JLabel("Numero de ID: ");
        add(idUsuario, c);
        
        c.gridx = 1;
        c.gridy = 1;
        idUsuarioTF = new JTextField("");
        idUsuarioTF.setForeground(Color.GRAY);
        
        add(idUsuarioTF, c);
        agregarPlaceholder(idUsuarioTF, "Numero de Identificacion");
        
        // Apartado para el nombre (Fila 2)
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 1;
        nombre = new JLabel("Nombre: ");
        add(nombre, c);
        
        c.gridx = 1;
        c.gridy = 2;
        nombreTF = new JTextField();
        nombreTF.setForeground(Color.GRAY);
        agregarPlaceholder(nombreTF, "Nombre del Usuario");
        add(nombreTF, c);
        
        // Autor (Fila 3)
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 1;
        apellido = new JLabel("Apellido: ");
        add(apellido, c);
        
        c.gridx = 1;
        c.gridy = 3;
        apellidoTF = new JTextField("");
        apellidoTF.setForeground(Color.GRAY);
        agregarPlaceholder(apellidoTF, "Apellido del Usuario");
        add(apellidoTF, c);
        
        // Genero (Fila 4)
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 1;
        correo = new JLabel("Correo: ");
        add(correo, c);
        
        c.gridx = 1;
        c.gridy = 4;
        correoTF = new JTextField("");
        agregarPlaceholder(correoTF, "Correo electronico");
        correoTF.setForeground(Color.GRAY);
        add(correoTF, c);
        
        // Edicion Fila 5
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 1;
        telefono = new JLabel("Telefono: ");
        add(telefono, c);
        
        c.gridx = 1;
        c.gridy = 5;
        telefonoTF = new JEnteroField("");
        telefonoTF.setForeground(Color.GRAY);
        add(telefonoTF, c);
        
        // Editorial Fila 6
        c.gridx = 0;
        c.gridy = 6;
        c.gridwidth = 1;
        tipo = new JLabel("Tipo: ");
        add(tipo, c);
        
        c.gridx = 1;
        c.gridy = 6;
        tipoTF = new JTextField("");
        tipoTF.setForeground(Color.GRAY);
        agregarPlaceholder(tipoTF, "Tipo de usuario");
        add(tipoTF, c);
        
        // Boton Registrar Fila 7
        c.gridx = 0;
        c.gridy = 7;
        c.gridwidth = 2;
        registrar = new JButton("Registrar");
        registrar.setBackground(new Color(25, 120, 80));
        registrar.setForeground(Color.WHITE);
        registrar.setFocusPainted(false);
        registrar.setBorderPainted(false);
        registrar.setBorder(new EmptyBorder(10, 22, 10, 22));
        registrar.setOpaque(true);
        add(registrar, c);
        
    }


    // Metodo que le agrega a los campos de texto una indicacion que se borra una vez que se empiece a modificar el campo
    private void agregarPlaceholder(JTextField field, String texto) {
        field.setText(texto);
        field.setForeground(Color.GRAY);
        
        field.addFocusListener(new FocusAdapter() {

            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(texto)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(texto);
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

    // Metodos Getters y Setters para agregarles comportamiento mediante el uso del controlador
    public JLabel getSubtitulo() {
        return subtitulo;
    }

    public void setSubtitulo(JLabel subtitulo) {
        this.subtitulo = subtitulo;
    }

    public JLabel getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(JLabel idUsuario) {
        this.idUsuario = idUsuario;
    }

    public JLabel getNombre() {
        return nombre;
    }

    public void setNombre(JLabel nombre) {
        this.nombre = nombre;
    }

    public JLabel getApellido() {
        return apellido;
    }

    public void setApellido(JLabel apellido) {
        this.apellido = apellido;
    }

    public JLabel getCorreo() {
        return correo;
    }

    public void setCorreo(JLabel correo) {
        this.correo = correo;
    }

    public JLabel getTelefono() {
        return telefono;
    }

    public void setTelefono(JLabel telefono) {
        this.telefono = telefono;
    }

    public JLabel getTipo() {
        return tipo;
    }

    public void setTipo(JLabel tipo) {
        this.tipo = tipo;
    }

    public String getIdUsuarioTF() {
        return idUsuarioTF.getText();
    }

    public void setIdUsuarioTF(JTextField idUsuarioTF) {
        this.idUsuarioTF = idUsuarioTF;
    }

    public String getNombreTF() {
        return nombreTF.getText();
    }

    public void setNombreTF(JTextField nombreTF) {
        this.nombreTF = nombreTF;
    }

    public String getApellidoTF() {
        return apellidoTF.getText();
    }

    public void setApellidoTF(JTextField apellidoTF) {
        this.apellidoTF = apellidoTF;
    }

    public String getCorreoTF() {
        return correoTF.getText();
    }

    public void setCorreoTF(JTextField correoTF) {
        this.correoTF = correoTF;
    }

    public String getTipoTF() {
        return tipoTF.getText();
    }

    public void setTipoTF(JTextField tipoTF) {
        this.tipoTF = tipoTF;
    }

    public String getTelefonoTF() {
        return telefonoTF.getText();
    }

    public void setTelefonoTF(JEnteroField telefonoTF) {
        this.telefonoTF = telefonoTF;
    }

    public JButton getBotonRegistrar() {
        return registrar;
    }

    public void setRegistrar(JButton registrar) {
        this.registrar = registrar;
    }
}


