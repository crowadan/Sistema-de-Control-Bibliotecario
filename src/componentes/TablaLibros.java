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
import modelo.Libro;

// Clase que funciona como un componente Tabla de Libros
public class TablaLibros extends JScrollPane {
    // Atributos de la tabla
    private JTable tabla;
    private DefaultTableModel modelo;
    
    // Constructor
    public TablaLibros() {
        String[] columnas = {"ID", "Título", "Autor", "Género", "Edición", "Editorial", "Cant.", "Disp."};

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

    // Metodo que sive para agregar un Libro a la tabla
    public void agregarFila(Libro libro) {
        Object[] fila = {
            libro.getIdLibro(),
            libro.getTitulo(),
            libro.getAutor(),
            libro.getGenero(),
            libro.getEdicion(),
            libro.getEditorial(),
            libro.getCantidad(),
            libro.getDisponibles()
        };
        modelo.addRow(fila);
    }

    public DefaultTableModel getModelo() {
        return modelo;
    }
}
