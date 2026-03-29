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
import modelo.Prestamo;

// Clase que funciona como un componente Tabla de Prestamos
public class TablaPrestamos extends JScrollPane {
    // Atributos de la tabla
    private JTable tabla;
    private DefaultTableModel modelo;

    // Constructor
    public TablaPrestamos() {
        String[] columnas = {"ID", "Usuario", "Libro", "F. Préstamo", "F. Devolución", "Estado"};

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.getTableHeader().setReorderingAllowed(false);
        setViewportView(tabla);
    }

    // Metodo que sive para agregar un Prestamo a la tabla
    public void agregarFila(Prestamo prestamo) {
        Object[] fila = {
            prestamo.getIdPrestamo(),
            prestamo.getNombreUsuario(),
            prestamo.getTituloLibro(),
            prestamo.getFechaPrestamoString(),
            prestamo.getFechaDevolucionString(),
            prestamo.getEstado()
        };
        modelo.addRow(fila);
    }

    public DefaultTableModel getModelo() {
        return modelo;
    }
}