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
import controlador.ControladorLibros;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

// Clase que actua como un componente que proporciona un formulario para el registro de Libros.
public class FormularioLibros extends JPanel {
    private ControladorLibros contLibros;
    private JLabel subtitulo, idLibro, titulo, autor, genero, edicion, editorial, cantidad;
    private JTextField idLibroTF, tituloTF, autorTF, generoTF, editorialTF;
    private JEnteroField edicionTF, cantidadTF;
    private JButton registrar;
    private TablaLibros tablaLibros;
    public FormularioLibros(TablaLibros tablaLibros) {
        this.tablaLibros = tablaLibros;
        crearFormulario();
        contLibros = new ControladorLibros(this, tablaLibros);
    }

    // Metodo para la creacion de formulario e inicializacion de sus componentes
    public void crearFormulario() {
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        // Apartado para el subtitulo
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.fill= GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(7,5,7,5);
        subtitulo = new JLabel("Registro de Libros", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        subtitulo.setForeground(new Color(25, 60, 115));
        add(subtitulo, c);
        
        // Apartado para el id del libro (Fila 1)
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 1;
        idLibro = new JLabel("Numero de ID: ");
        add(idLibro, c);
        
        c.gridx = 1;
        c.gridy = 1;
        idLibroTF = new JTextField("");
        idLibroTF.setForeground(Color.GRAY);
        
        add(idLibroTF, c);
        agregarPlaceholder(idLibroTF, "Numero de Identificacion");

        // Apartado para el titulo (Fila 2)
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 1;
        titulo = new JLabel("Titulo: ");
        add(titulo, c);
        
        c.gridx = 1;
        c.gridy = 2;
        tituloTF = new JTextField();
        tituloTF.setForeground(Color.GRAY);
        agregarPlaceholder(tituloTF, "Nombre del libro");
        add(tituloTF, c);
        
        // Autor (Fila 3)
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 1;
        autor = new JLabel("Autor: ");
        add(autor, c);
        
        c.gridx = 1;
        c.gridy = 3;
        autorTF = new JTextField("");
        autorTF.setForeground(Color.GRAY);
        agregarPlaceholder(autorTF, "Autor del libro");
        add(autorTF, c);
        
        // Genero (Fila 4)
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 1;
        genero = new JLabel("Genero: ");
        add(genero, c);
        
        c.gridx = 1;
        c.gridy = 4;
        generoTF = new JTextField("");
        agregarPlaceholder(generoTF, "Genero del libro");
        generoTF.setForeground(Color.GRAY);
        add(generoTF, c);
        
        // Edicion Fila 5
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 1;
        edicion = new JLabel("Edicion: ");
        add(edicion, c);
        
        c.gridx = 1;
        c.gridy = 5;
        edicionTF = new JEnteroField("");
        edicionTF.setForeground(Color.GRAY);
        add(edicionTF, c);
        
        // Editorial Fila 6
        c.gridx = 0;
        c.gridy = 6;
        c.gridwidth = 1;
        editorial = new JLabel("Editorial: ");
        add(editorial, c);
        
        c.gridx = 1;
        c.gridy = 6;
        editorialTF = new JTextField("");
        editorialTF.setForeground(Color.GRAY);
        agregarPlaceholder(editorialTF, "Editorial");
        add(editorialTF, c);
        
        // Cantidad de libros Fila 6
        c.gridx = 0;
        c.gridy = 7;
        c.gridwidth = 1;
        cantidad = new JLabel("Cantidad: ");
        add(cantidad, c);
        
        c.gridx = 1;
        c.gridy = 7;
        cantidadTF = new JEnteroField("");
        cantidadTF.setForeground(Color.GRAY);
        add(cantidadTF, c);
        
        // Boton Registrar Fila 7
        c.gridx = 0;
        c.gridy = 8;
        c.gridwidth = 2;
        registrar = new JButton("Registrar");
        registrar.setBackground(new Color(25, 120, 80));
        registrar.setForeground(Color.WHITE);
        registrar.setFocusPainted(false);
        registrar.setBorderPainted(false);
        registrar.setBorder(new EmptyBorder(10, 22, 10, 22));
        registrar.setOpaque(true);
        add(registrar, c);
        
    }

    // Metodo que le agrega a los campos de texto una indicacion que se borra una vez que se empiece a modificar el campo
    private void agregarPlaceholder(JTextField field, String texto) {
        field.setText(texto);
        field.setForeground(Color.GRAY);
        
        field.addFocusListener(new FocusAdapter() {

        @Override
        public void focusGained(FocusEvent e) {
            if (field.getText().equals(texto)) {
                field.setText("");
                field.setForeground(Color.BLACK);
            }
        }

        @Override
        public void focusLost(FocusEvent e) {
            if (field.getText().isEmpty()) {
                field.setText(texto);
                field.setForeground(Color.GRAY);
            }
        }
    });
}
    // Metodos Getters y Setters para agregarles comportamiento mediante el uso del controlador
    public String getIdLibro() {
        return idLibroTF.getText();
    }

    public String getTitulo() {
        return tituloTF.getText();
    }

    public String getAutor() {
        return autorTF.getText();
    }

    public String getGenero() {
        return generoTF.getText();
    }

    public String getEdicionTF() {
        return edicionTF.getText();
    }
    
    public int getEdicion() {
        return Integer.parseInt(edicionTF.getText());
    }
    

    public String getEditorial() {
        return editorialTF.getText();
    }
    
    public String getCantidadTF() {
        return cantidadTF.getText();
    }
    
    public int getCantidad() {
        return Integer.parseInt(cantidadTF.getText());
    }

    public JButton getBotonRegistrar() {
        return registrar;
    }
}
