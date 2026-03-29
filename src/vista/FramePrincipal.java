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

import componentes.*;
import controlador.ControladorArchivos;
import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.*;

// Frame principal que contendra la visualizacion de los diferentes apartados a traves del uso del panel Central
public class FramePrincipal extends JFrame{
    //Atributos
    private JPanel panelCentral;
    //Contructor 
    public FramePrincipal() {
        super("Sistema de Control Bibliotecario");
        crearFrame();

    }
    
    //Metodos
    // Metodo principal para la configuracion del frame
    public void crearFrame(){
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(850,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setBackground(Color.white);
        crearMenu();
        
        panelCentral = new JPanel();
        add(panelCentral, BorderLayout.CENTER);

        new ControladorArchivos().cargarTodo();

        setPanelInicio();
        setVisible(true);
    }

    // Metodo para la creacion del MenuBar
    public void crearMenu() {
        MenuBiblioteca mb = new MenuBiblioteca(this);
        this.setJMenuBar(mb);
    }

    // Metodo para establecer el panel central inicial, para cuando inicie la aplicacion.
    public void setPanelInicio() {
        panelCentral = new PanelInicio(this);
        add(panelCentral, BorderLayout.CENTER);
        revalidate();                 
        repaint();
    }

    // Metodo para actualizar el panel central (navegar entre paneles)
    public void setPanel(JPanel nuevoPanel) {
        remove(panelCentral);         
        panelCentral = nuevoPanel;
        add(panelCentral, BorderLayout.CENTER);
        revalidate();                 
        repaint();
    }
}
