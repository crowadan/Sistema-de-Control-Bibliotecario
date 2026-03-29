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

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

// Panel que muestra una serie de botones que dirigen a los diferentes apartados de la gestion de los Libros (altas, bajas, cambios y vista).
public class PanelGestionarLibros extends JPanel implements ActionListener {
    // Atributos
    private JPanel norte, contenedor, tarjeta, pnlBotones;
    private JLabel icono, titulo, subtitulo;
    private JButton regresar, registrar, modificar, eliminar, visualizar;
    private FramePrincipal framePrincipal;
    // Constructor
    public PanelGestionarLibros(FramePrincipal framePrincipal) {
        this.framePrincipal = framePrincipal;
        crearPanel();
    }

    // Metodo para crear el panel, el cual contiene en la zona norte un titulo y un boton para regresar, en el centro tiene un panel con una tarjeta central
    // que contiene 4 botones que dirigen a cada uno de los apartados
    public void crearPanel() {
        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout());

        // Panel norte
        norte = new JPanel(new BorderLayout());
        norte.setBackground(new Color(245, 245, 245));
        norte.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 0, 10));

        // Boton que regresa al inicio
        regresar = new JButton("<");
        regresar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        regresar.setBackground(new Color(25, 60, 115));
        regresar.setForeground(Color.WHITE);
        regresar.setFocusPainted(false);
        regresar.setBorderPainted(false);
        regresar.setOpaque(true);
        regresar.setPreferredSize(new Dimension(50, 40));
        regresar.addActionListener(this);
        norte.add(regresar, BorderLayout.LINE_START);

        add(norte, BorderLayout.NORTH);

        // panel central
        contenedor = new JPanel(new GridBagLayout());
        contenedor.setBackground(new Color(245, 245, 245));
        contenedor.add(crearTarjeta()); // extrae la tarjeta a un método aparte
        add(contenedor, BorderLayout.CENTER);
    }

    // creacion de la tarjeta central que contiene los botones
    private JPanel crearTarjeta() {
        tarjeta = new JPanel();
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(40, 60, 40, 60)
        ));

        icono = new JLabel("📚", SwingConstants.CENTER);
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        icono.setAlignmentX(Component.CENTER_ALIGNMENT);

        titulo = new JLabel("Gestion de Libros");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(new Color(25, 60, 115));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        subtitulo = new JLabel("Seleccione una opción del menú de libros");
        subtitulo.setForeground(Color.GRAY);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        pnlBotones = new JPanel(new GridLayout(1, 4, 15, 0));
        pnlBotones.setBackground(Color.WHITE);
        pnlBotones.setMaximumSize(new Dimension(700, 150));
        pnlBotones.setBorder(new EmptyBorder(30, 0, 0, 0));

        // Creacion de los botones
        registrar = new JButton("Registrar");
        registrar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        registrar.setBackground(new Color(25, 60, 115));
        registrar.setForeground(Color.WHITE);
        registrar.addActionListener(this);
        pnlBotones.add(registrar);

        modificar = new JButton("Modificar");
        modificar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        modificar.setBackground(new Color(25, 60, 115));
        modificar.setForeground(Color.WHITE);
        modificar.addActionListener(this);
        pnlBotones.add(modificar);

        eliminar = new JButton("Eliminar");
        eliminar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        eliminar.setBackground(new Color(25, 60, 115));
        eliminar.setForeground(Color.WHITE);
        eliminar.addActionListener(this);
        pnlBotones.add(eliminar);

        visualizar = new JButton("Visualizar");
        visualizar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        visualizar.setBackground(new Color(25, 60, 115));
        visualizar.setForeground(Color.WHITE);
        visualizar.addActionListener(this);
        pnlBotones.add(visualizar);

        // Colocandolos en el panel
        pnlBotones.add(registrar);
        pnlBotones.add(modificar);
        pnlBotones.add(eliminar);
        pnlBotones.add(visualizar);

        // añadiendo los elementos a la tarjeta (icono, titulo, subtitulo y el panel con 4 botones)
        tarjeta.add(icono);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 20)));
        tarjeta.add(titulo);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 10)));
        tarjeta.add(subtitulo);
        tarjeta.add(new JSeparator());
        tarjeta.add(pnlBotones);

        return tarjeta;
    }

    // Escuchador para cada uno de los botones
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == registrar) {
            PanelRegistrarLibro panel = new PanelRegistrarLibro(framePrincipal);
            framePrincipal.setPanel(panel);
        }

        if(e.getSource() == modificar) {
            PanelModificarLibro panelModLibro = new PanelModificarLibro(framePrincipal);
            framePrincipal.setPanel(panelModLibro);
        }

        if(e.getSource() == eliminar) {
            PanelEliminarLibro panelElLibro = new PanelEliminarLibro(framePrincipal);
            framePrincipal.setPanel(panelElLibro);
        }

        if(e.getSource() == visualizar) {
            PanelTablaLibros panelTablaLibros = new PanelTablaLibros(framePrincipal);
            framePrincipal.setPanel(panelTablaLibros);
        }

        if(e.getSource() == regresar) {
            framePrincipal.setPanel(new PanelInicio(framePrincipal));
        }
    }
}
