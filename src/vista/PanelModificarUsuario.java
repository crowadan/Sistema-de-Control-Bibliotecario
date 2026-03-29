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
package vista;


import componentes.FormularioModificarUsuario;
import componentes.TablaUsuarios;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

// Panel que nos muestra un buscador y un formulario para la modificacion de usuarios
public class PanelModificarUsuario extends JPanel implements ActionListener {
    // Atributos
    private JLabel titulo;
    private JPanel norte, contenedor;
    private TablaUsuarios tabla;
    private FormularioModificarUsuario formulario;
    private JButton regresar;
    private FramePrincipal framePrincipal;
    
    // Constructor
    public PanelModificarUsuario(FramePrincipal framePrincipal) {
        this.framePrincipal = framePrincipal;
        crearPanel();
    }

    // Metodo que permite la creacion y la organizacion visual del panel
    private void crearPanel() {
        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout(10, 10));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Creacion del panel norte que contiene el titulo y el boton de regreso.
        norte = new JPanel(new BorderLayout());
        norte.setBackground(new Color(245, 245, 245));
        titulo = new JLabel("MODIFICAR UN USUARIO", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(new Color(44, 62, 80));
        norte.add(titulo, BorderLayout.CENTER);

        // Creacion del boton regresar
        regresar = new JButton("<");
        regresar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        regresar.setBackground(new Color(25, 60, 115));
        regresar.setForeground(Color.WHITE);
        regresar.setFocusPainted(false);
        regresar.setBorderPainted(false);
        regresar.setOpaque(true);
        regresar.setPreferredSize(new Dimension(50, 40));
        regresar.addActionListener(this);
        norte.add(regresar, BorderLayout.LINE_START);

        add(norte, BorderLayout.NORTH);
        formulario = new FormularioModificarUsuario();
        add(formulario, BorderLayout.CENTER);
    }

    // Escuchador del boton regresar
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == regresar) {
            PanelGestionarUsuarios gestionar = new PanelGestionarUsuarios(framePrincipal);
            framePrincipal.setPanel(gestionar);
        }
    }
}