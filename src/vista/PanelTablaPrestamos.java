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

import javax.swing.*;
import componentes.*;
import controlador.ControladorPrestamos;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Panel que nos proporciona la visualizacion de los prestamos registrados a traves de una tabla.
public class PanelTablaPrestamos extends JPanel implements ActionListener {
    // Atributos
    private JPanel norte, contenedor;
    private JLabel titulo; 
    private TablaPrestamos tabla; 
    private ControladorPrestamos controlador;
    private JButton regresar;
    private FramePrincipal framePrincipal;
    // Contructor
    public PanelTablaPrestamos(FramePrincipal framePrincipal) {
        this.framePrincipal = framePrincipal;
        crearPanel();
        this.controlador = new ControladorPrestamos(this, tabla);
    }

    // Panel que nos proporciona la visualizacion de los prestamos registrados a traves de una tabla.
    private void crearPanel() {
        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout(10, 10));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Creacion del panel norte que contiene el titulo y el boton de regreso.
        norte = new JPanel(new BorderLayout());
        norte.setBackground(new Color(245, 245, 245));
        titulo = new JLabel("PRESTAMOS REGISTRADOS", SwingConstants.CENTER);
        Font font = new Font("Segoe UI", Font.BOLD, 24);
        titulo.setFont(font);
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
        contenedor();
        add(contenedor, BorderLayout.CENTER);
    }

    // Contenedor que va en el centro y que contiene la tabla de visualizacion
    private void contenedor() {
        contenedor = new JPanel();
        contenedor.setBackground(Color.LIGHT_GRAY);
        contenedor.setLayout(new BorderLayout());
        tabla = new TablaPrestamos();
        contenedor.add(tabla, BorderLayout.CENTER);
    }

    // Escuchador del boton regresar
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == regresar) {
            PanelGestionarPrestamos gestionar = new PanelGestionarPrestamos(framePrincipal);
            framePrincipal.setPanel(gestionar);
        }
    }
}
