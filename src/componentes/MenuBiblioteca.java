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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import controlador.ControladorArchivos;
import vista.*;

// Clase que proporciona un menu bar que permite movernos entre los distintos apartados del sistema.
public class MenuBiblioteca extends JMenuBar implements ActionListener{
    //Atributos
    private FramePrincipal framePrincipal;
    private JMenu archivo, gestionar, registrar, modificar, eliminar, prestamos, vista;
    private JMenuItem guardar, salir, libros, usuarios, prestamosG, libro, usuario, modLibro, modUsuario, elLibro, elUsuario, nuevoPrestamo, devolucion, tablaLibros, tablaUsuarios, tablaPrestamos;
    
    //Contructor
    public MenuBiblioteca(FramePrincipal framePrincipal) {
        this.framePrincipal = framePrincipal;
        crearMenu();
        
    }
    
    //Metodos
    // Metodo que sirve para la creacion del menu, junto con sus submenus
    public void crearMenu() {
        // Apartado de Archivo
        archivo = new JMenu("Archivo");
        guardar = new JMenuItem("Guardar");
        guardar.addActionListener(this);
        salir = new JMenuItem("Salir");
        salir.addActionListener(this);
        archivo.add(guardar);
        archivo.add(salir);
        add(archivo);

        // Apartado de gestion
        gestionar = new JMenu("Gestion");
        libros = new JMenuItem("Libros");
        libros.addActionListener(this);
        usuarios = new JMenuItem("Usuarios");
        usuarios.addActionListener(this);
        prestamosG = new JMenuItem("Prestamos");
        prestamosG.addActionListener(this);
        gestionar.add(libros);
        gestionar.add(usuarios);
        gestionar.add(prestamosG);
        add(gestionar);

        // Apartado de registro
        registrar = new JMenu("Registrar");
        libro = new JMenuItem("Nuevo Libro");
        libro.addActionListener(this);
        usuario = new JMenuItem("Nuevo Usuario");
        usuario.addActionListener(this);
        registrar.add(libro);
        registrar.add(usuario);
        add(registrar);

        // Apartado de modificaciones
        modificar = new JMenu("Modificar");
        modLibro = new JMenuItem("Modificar un Libro");
        modLibro.addActionListener(this);
        modUsuario = new JMenuItem("Modificar un Usuario");
        modUsuario.addActionListener(this);
        modificar.add(modLibro);
        modificar.add(modUsuario);
        add(modificar);

        // Apartado de bajas
        eliminar = new JMenu("Bajas");
        elLibro = new JMenuItem("Eliminar Libro");
        elLibro.addActionListener(this);
        elUsuario = new JMenuItem("Eliminar Usuario");
        elUsuario.addActionListener(this);
        eliminar.add(elLibro);
        eliminar.add(elUsuario);
        add(eliminar);

        // Apartado de prestamos
        prestamos = new JMenu("Prestamos");
        nuevoPrestamo = new JMenuItem("Nuevo Prestamo");
        nuevoPrestamo.addActionListener(this);
        devolucion = new JMenuItem("Gestionar Devolucion");
        devolucion.addActionListener(this);
        prestamos.add(nuevoPrestamo);
        prestamos.add(devolucion);
        add(prestamos);

        // Apartado de vista de tablas
        vista = new JMenu("Vista");
        tablaLibros = new JMenuItem("Visualizar Libros");
        tablaLibros.addActionListener(this);
        tablaUsuarios = new JMenuItem("Visualizar Usuarios");
        tablaUsuarios.addActionListener(this);
        tablaPrestamos = new JMenuItem("Visualizar Prestamos");
        tablaPrestamos.addActionListener(this);
        vista.add(tablaLibros);
        vista.add(tablaUsuarios);
        vista.add(tablaPrestamos);
        add(vista);
    }

    // Escuchador que segun el submenu seleccionado actualiza el panel central del Frame Principal.
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == salir) {
            int salida = JOptionPane.showConfirmDialog(null, "¿Está seguro que desea salir del sistema?", "Confirmar Salida", JOptionPane.YES_NO_OPTION);
            if(salida == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }

        if(e.getSource() == guardar) {
            ControladorArchivos archivos = new ControladorArchivos();
            archivos.guardarTodo();
        }

        if(e.getSource() == libros) {
            PanelGestionarLibros gestionarLibros = new PanelGestionarLibros(framePrincipal);
            framePrincipal.setPanel(gestionarLibros);
        }

        if(e.getSource() == usuarios) {
            PanelGestionarUsuarios gestionarUsuarios = new PanelGestionarUsuarios(framePrincipal);
            framePrincipal.setPanel(gestionarUsuarios);
        }
        if (e.getSource() == prestamosG) {
            PanelGestionarPrestamos gestionarPrestamos = new PanelGestionarPrestamos(framePrincipal);
            framePrincipal.setPanel(gestionarPrestamos);
        }

        if (e.getSource() == libro) {
            PanelRegistrarLibro panel = new PanelRegistrarLibro(framePrincipal);
            framePrincipal.setPanel(panel);
        }
        
        if(e.getSource() == tablaLibros) {
            PanelTablaLibros panelLibros = new PanelTablaLibros(framePrincipal);
            framePrincipal.setPanel(panelLibros);
        }
        
        if(e.getSource() == usuario) {
            PanelRegistrarUsuario panel = new PanelRegistrarUsuario(framePrincipal);
            framePrincipal.setPanel(panel);
        }
        
        if(e.getSource() == tablaUsuarios) {
            PanelTablaUsuarios panelUsuarios = new PanelTablaUsuarios(framePrincipal);
            framePrincipal.setPanel(panelUsuarios);
        }
        
        if(e.getSource() == modLibro) {
            PanelModificarLibro panelModLibro = new PanelModificarLibro(framePrincipal);
            framePrincipal.setPanel(panelModLibro);
        }
        
        if(e.getSource() == modUsuario) {
            PanelModificarUsuario panelModUsuario = new PanelModificarUsuario(framePrincipal);
            framePrincipal.setPanel(panelModUsuario);
        }
        
        if(e.getSource() == elLibro) {
            PanelEliminarLibro panelElLibro = new PanelEliminarLibro(framePrincipal);
            framePrincipal.setPanel(panelElLibro);
        }
        
        if(e.getSource() == elUsuario) {
            PanelEliminarUsuario panelElUsuario = new PanelEliminarUsuario(framePrincipal);
            framePrincipal.setPanel(panelElUsuario);
        }
        
        if(e.getSource() == nuevoPrestamo) {
            PanelRegistrarPrestamo panelPrestamo = new PanelRegistrarPrestamo(framePrincipal);
            framePrincipal.setPanel(panelPrestamo);
        }

        if(e.getSource() == devolucion) {
            PanelDevolverPrestamo panelDevolucion = new PanelDevolverPrestamo(framePrincipal);
            framePrincipal.setPanel(panelDevolucion);
        }

        if(e.getSource() == tablaPrestamos) {
            PanelTablaPrestamos panelPrestamos = new PanelTablaPrestamos(framePrincipal);
            framePrincipal.setPanel(panelPrestamos);
        }

    }

}
