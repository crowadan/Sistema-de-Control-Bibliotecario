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

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.Usuario;

// Clase que funciona como un componente Tabla de Usuarios
public class TablaUsuarios extends JScrollPane{
        // Atributos de la tabla
    private JTable tabla;
    private DefaultTableModel modelo;
    
    // Constructor
    public TablaUsuarios() {
        String[] columnas = {"ID", "Nombre", "Apellido", "Correo", "Telefono", "Tipo", "Prestamos"};

        // Sobrescribimos isCellEditable para que no se pueda editar directamente en la tabla
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.getTableHeader().setReorderingAllowed(false); // Evita mover columnas
        setViewportView(tabla); // Agrega la tabla al JScrollPane
    }

    // Metodo que sive para agregar un Usuario a la tabla
    public void agregarFila(Usuario usuario) {
        Object[] fila = {
            usuario.getId(),
            usuario.getNombre(),
            usuario.getApellido(),
            usuario.getCorreo(),
            usuario.getTelefono(),
            usuario.getTipo(),
            usuario.getPrestamosActivos()
        };
        modelo.addRow(fila);
    }

    public DefaultTableModel getModelo() {
        return modelo;
    }
}
