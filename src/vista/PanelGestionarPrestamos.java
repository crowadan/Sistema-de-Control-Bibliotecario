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

// Panel que muestra una serie de botones que dirigen a los diferentes apartados de la gestion de los Prestamos (altas, bajas y vista).
public class PanelGestionarPrestamos extends JPanel implements ActionListener {
    // Atributos
    private JPanel norte, contenedor, tarjeta, pnlBotones;
    private JLabel icono, titulo, subtitulo;
    private JButton regresar, nuevo, devoluciones, visualizar;
    private FramePrincipal framePrincipal;
    // Constructor
    public PanelGestionarPrestamos(FramePrincipal framePrincipal) {
        this.framePrincipal = framePrincipal;
        crearPanel();
    }

    // Metodo para crear el panel, el cual contiene en la zona norte un titulo y un boton para regresar, en el centro tiene un panel con una tarjeta central
    // que contiene 3 botones que dirigen a cada uno de los apartados
    public void crearPanel() {
        // Configuración de la ventana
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
        contenedor.add(crearTarjeta()); // extrae la tarjeta a traves del metodo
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

        // Título
        titulo = new JLabel("Gestion de Prestamos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(new Color(25, 60, 115)); // Azul oscuro
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtítulo
        subtitulo = new JLabel("Seleccione una opción del menú de prestamos");
        subtitulo.setForeground(Color.GRAY);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Creacion del panel que contiene los botones
        pnlBotones = new JPanel(new GridLayout(1, 3, 15, 0));
        pnlBotones.setBackground(Color.WHITE);
        pnlBotones.setMaximumSize(new Dimension(700, 150));
        pnlBotones.setBorder(new EmptyBorder(30, 0, 0, 0));

        // Creacion de los botones
        nuevo = new JButton("Generar");
        nuevo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        nuevo.setBackground(new Color(25, 60, 115));
        nuevo.setForeground(Color.WHITE);
        nuevo.addActionListener(this);
        pnlBotones.add(nuevo);

        devoluciones = new JButton("Devoluciones");
        devoluciones.setFont(new Font("Segoe UI", Font.BOLD, 18));
        devoluciones.setBackground(new Color(25, 60, 115));
        devoluciones.setForeground(Color.WHITE);
        devoluciones.addActionListener(this);
        pnlBotones.add(devoluciones);

        visualizar = new JButton("Visualizar");
        visualizar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        visualizar.setBackground(new Color(25, 60, 115));
        visualizar.setForeground(Color.WHITE);
        visualizar.addActionListener(this);
        pnlBotones.add(visualizar);

        // añadiendo los elementos a la tarjeta (icono, titulo, subtitulo y el panel con 3 botones)
        tarjeta.add(icono);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 20)));
        tarjeta.add(titulo);
        tarjeta.add(Box.createRigidArea(new Dimension(0, 10)));
        tarjeta.add(subtitulo);
        tarjeta.add(new JSeparator()); // Línea divisoria opcional
        tarjeta.add(pnlBotones);

        return tarjeta;
    }

    // Escuchador para cada uno de los botones
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == nuevo) {
            PanelRegistrarPrestamo panel = new PanelRegistrarPrestamo(framePrincipal);
            framePrincipal.setPanel(panel);
        }

        if(e.getSource() == devoluciones) {
            PanelDevolverPrestamo devolverPrestamo = new PanelDevolverPrestamo(framePrincipal);
            framePrincipal.setPanel(devolverPrestamo);
        }

        if(e.getSource() == visualizar) {
            PanelTablaPrestamos tablaPrestamos = new PanelTablaPrestamos(framePrincipal);
            framePrincipal.setPanel(tablaPrestamos);
        }

        if(e.getSource() == regresar) {
            framePrincipal.setPanel(new PanelInicio(framePrincipal));
        }

    }
}
