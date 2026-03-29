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
package controlador;

import componentes.FormularioUsuarios;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import componentes.TablaUsuarios;
import modelo.Usuario;

// Controlador que permite la gestion de los Usuarios en el ArrayList.
public class ControladorUsuarios implements ActionListener {
    // Atributos
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private FormularioUsuarios formulario;
    private TablaUsuarios tablaUsuarios;

    // Contructor para la conexion con el Formulario de Usuarios
    public ControladorUsuarios(FormularioUsuarios formulario, TablaUsuarios tablaUsuarios) {
        this.formulario = formulario;
        this.tablaUsuarios = tablaUsuarios;
        formulario.getBotonRegistrar().addActionListener(this);
        cargarTabla();
    }

    // Constructor para la conexion con la Tabla de Usuarios
    public ControladorUsuarios(JPanel tabla, TablaUsuarios tablaUsuarios) {
        this.tablaUsuarios = tablaUsuarios;
        cargarTabla();
    }

    // Metodo para cargar los valores del ArrayList en la tabla
    public void cargarTabla() {
        tablaUsuarios.getModelo().setRowCount(0); // limpia filas anteriores
        for (Usuario u : usuarios) {
            tablaUsuarios.agregarFila(u);
        }
    }

    // Metodos para el control del ArrayList
    // Para agregar un usuario nuevo
    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    // Metodo para obtener acceso al arreglo
    public static ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    // Metodo que sirve para la modificacion de un usuario
    public static void modificarUsuario(int indice, Usuario usuarioActualizado) {
        usuarios.set(indice, usuarioActualizado);
    }

    // Metodo para eliminar un usuario del arreglo
    public static void eliminarUsuario(int indice) {
        usuarios.remove(indice);
    }

    // Metodo para validar que los ID's no se repitan
    public static boolean existeIdUsuario(String id) {
        for (Usuario u: usuarios) {
            if (u.getId().equals(id)) {
                return true; // Si el ID existe retorna verdadero
            }
        }
        return false; // Si no existe retorna falso
    }

    // Escuchador para el formulario
    @Override
    public void actionPerformed(ActionEvent e) {
        // Validacion de que los campos no esten vacios
        if (formulario.getIdUsuarioTF().equals("Numero de Identificacion") || formulario.getNombreTF().equals("Nombre del Usuario") || formulario.getApellidoTF().equals("Apellido del Usuario") || formulario.getCorreoTF().equals("Correo electronico") || formulario.getTipoTF().equals("Tipo de usuario")) {
            JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos.");
            return;
        }

        // Validacion de que el ID no este repetido
        if(existeIdUsuario(formulario.getIdUsuarioTF())) {
            JOptionPane.showMessageDialog(null,
                    "Ya existe un usuario con el ID [" + formulario.getIdUsuarioTF() + "].", "ID duplicado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Si las validaciones se cumplen, se recuperan los datos ingresados en los campos y se crea un nuevo objeto Usuario
        Usuario usuario = new Usuario(
                formulario.getIdUsuarioTF(),
                formulario.getNombreTF(),
                formulario.getApellidoTF(),
                formulario.getCorreoTF(),
                formulario.getTelefonoTF(),
                formulario.getTipoTF(),
                0
        );

        // Se agrega el nuevo Usuario en el Array
        agregarUsuario(usuario);
        tablaUsuarios.agregarFila(usuario);


        // Si todo sale bien se lanza un mensaje
        JOptionPane.showMessageDialog(null, "Usuario Registrado con Exito!", "Exito", JOptionPane.INFORMATION_MESSAGE);
    }
}
