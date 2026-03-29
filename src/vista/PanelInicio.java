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

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

// Panel inicial que muestra un menu de 4 opciones donde se puede navegar a los gestores de cada apartado
public class PanelInicio extends JPanel implements ActionListener {
    // Atributos
    private JPanel centro, pnlBotones;
    private JLabel icono, titulo, subtitulo; 
    private JButton libros, usuarios, prestamos, devoluciones;
    private FramePrincipal framePrincipal;

    // Constructor
    public PanelInicio(FramePrincipal framePrincipal) {
        this.framePrincipal = framePrincipal;
        crearPanel();
    }

    // Metodo para la creacion del panel Inicial
    public void crearPanel() {
        // Configuración de la ventana
        setSize(900, 600);
        setBackground(new Color(245, 245, 245)); // Fondo gris claro
        setLayout(new GridBagLayout()); // Para centrar la tarjeta blanca

        // Tarjeta central del panel
        centro = new JPanel();
        centro.setBackground(Color.WHITE);
        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));
        centro.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(40, 60, 40, 60)
        ));

        // Icono Principal
        icono = new JLabel("📚", SwingConstants.CENTER);
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        icono.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Título
        titulo = new JLabel("Sistema de Control Bibliotecario");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(new Color(25, 60, 115)); // Azul oscuro
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtítulo
        subtitulo = new JLabel("Seleccione una opción del menú para comenzar");
        subtitulo.setForeground(Color.GRAY);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Panel para contener los botones
        pnlBotones = new JPanel(new GridLayout(1, 4, 15, 0));
        pnlBotones.setBackground(Color.WHITE);
        pnlBotones.setMaximumSize(new Dimension(700, 150));
        pnlBotones.setBorder(new EmptyBorder(30, 0, 0, 0));

        // Crear los 4 botones
        libros = new JButton("Libros");
        libros.setFont(new Font("Segoe UI", Font.BOLD, 18));
        libros.setBackground(new Color(25, 60, 115));
        libros.setForeground(Color.WHITE);
        libros.addActionListener(this);
        pnlBotones.add(libros);

        usuarios = new JButton("Usuarios");
        usuarios.setFont(new Font("Segoe UI", Font.BOLD, 18));
        usuarios.setBackground(new Color(25, 60, 115));
        usuarios.setForeground(Color.WHITE);
        usuarios.addActionListener(this);
        pnlBotones.add(usuarios);

        prestamos = new JButton("Prestamos");
        prestamos.setFont(new Font("Segoe UI", Font.BOLD, 18));
        prestamos.setBackground(new Color(25, 60, 115));
        prestamos.setForeground(Color.WHITE);
        prestamos.addActionListener(this);
        pnlBotones.add(prestamos);

        devoluciones = new JButton("Devoluciones");
        devoluciones.setFont(new Font("Segoe UI", Font.BOLD, 18));
        devoluciones.setBackground(new Color(25, 60, 115));
        devoluciones.setForeground(Color.WHITE);
        devoluciones.addActionListener(this);
        pnlBotones.add(devoluciones);

        // Ensamblar la tarjeta (el panel centro)
        centro.add(icono);
        centro.add(Box.createRigidArea(new Dimension(0, 20)));
        centro.add(titulo);
        centro.add(Box.createRigidArea(new Dimension(0, 10)));
        centro.add(subtitulo);
        centro.add(new JSeparator()); // Línea divisoria opcional
        centro.add(pnlBotones);

        add(centro); // Añadir tarjeta al frame principal
    }

    // Escuchador para los botones, segun la opcion, cambia el panel central del frame
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == libros) {
            PanelGestionarLibros libros = new PanelGestionarLibros(framePrincipal);
            framePrincipal.setPanel(libros);
        }

        if(e.getSource() == usuarios) {
            PanelGestionarUsuarios usuarios = new PanelGestionarUsuarios(framePrincipal);
            framePrincipal.setPanel(usuarios);
        }

        if(e.getSource() == prestamos) {
            PanelGestionarPrestamos prestamos = new PanelGestionarPrestamos(framePrincipal);
            framePrincipal.setPanel(prestamos);
        }

        if(e.getSource() == devoluciones) {
            PanelDevolverPrestamo devoluciones = new PanelDevolverPrestamo(framePrincipal);
            framePrincipal.setPanel(devoluciones);
        }
    }
}
