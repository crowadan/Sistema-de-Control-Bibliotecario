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

import componentes.FormularioPrestamos;
import componentes.TablaPrestamos;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

// Panel que proporciona el formulario y la visualizacion de los prestamos registrados
public class PanelRegistrarPrestamo extends JPanel implements ActionListener {
    // Atributos
    private JLabel titulo;
    private JPanel norte, contenedor;
    private FormularioPrestamos formulario;
    private TablaPrestamos tabla;
    private JButton regresar;
    private FramePrincipal framePrincipal;
    //Contructor
    public PanelRegistrarPrestamo(FramePrincipal framePrincipal) {
        this.framePrincipal = framePrincipal;
        crearPanel();
    }

    // Metodo que permite la creacion y la organizacion visual del panel
    public void crearPanel() {
        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout(10, 10));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Creacion del panel norte que contiene el titulo y el boton de regreso.
        norte = new JPanel(new BorderLayout());
        norte.setBackground(new Color(245, 245, 245));
        titulo = new JLabel("CONTROL DE PRESTAMOS", SwingConstants.CENTER);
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

    // Contenedor que va en el centro y que contiene el formulario y la tabla de visualizacion
    public void contenedor() {
        // Creacion del contenedor
        contenedor = new JPanel();
        contenedor.setBackground(new Color(245, 245, 245));
        contenedor.setLayout(new GridLayout(0, 2, 10, 10));

        // Creacion de la tabla y el formulario
        tabla = new TablaPrestamos();
        formulario = new FormularioPrestamos(tabla);
        contenedor.add(formulario);
        contenedor.add(tabla);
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
