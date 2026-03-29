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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import modelo.Libro;

// Clase que tiene un Formulario contenido en un Panel cuya funcionalidad es mostrar un campo en el cual se pueda ingresar un ID
// de un libro para su localizacion y eliminacion
public class FormularioEliminarLibro extends JPanel implements ActionListener{
    // Atributos de la clase (componentes que tiene)
    private JLabel lblBuscar, lblResultado;
    private JTextField idBuscarTF;
    private JButton btnBuscar;
    private JLabel lblTitulo, lblAutor, lblGenero, lblEdicion, lblEditorial, lblCantidad;
    private JTextField tituloTF, autorTF, generoTF, editorialTF;
    private JEnteroField edicionTF, cantidadTF;
    private JButton btnEliminar;
    private JSeparator separador;
    private Libro libroEncontrado;
    private int indiceEncontrado;

    public FormularioEliminarLibro() {
        crearFormulario();
    }

    // Metodo para la creacion del formulario e inicializacion de sus componentes.
    private void crearFormulario() {
        // Configuracion basica
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(7, 5, 7, 5);

        // Apartado del subtitulo
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        JLabel subtitulo = new JLabel("Eliminar libro por ID", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        subtitulo.setForeground(new Color(25, 60, 115));
        add(subtitulo, c);

        // Apartado del ID del Libro
        c.gridx = 0; 
        c.gridy = 1; 
        c.gridwidth = 1;
        lblBuscar = new JLabel("ID del libro:");
        add(lblBuscar, c);

        // Campo para introducir el ID
        c.gridx = 1; 
        c.gridy = 1;
        idBuscarTF = new JTextField();
        add(idBuscarTF, c);

        // Apartado del boton Buscar
        c.gridx = 0; 
        c.gridy = 2; 
        c.gridwidth = 2;
        btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(25, 60, 115));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBorderPainted(false);
        btnBuscar.setBorder(new EmptyBorder(10, 22, 10, 22));
        btnBuscar.setOpaque(true);
        add(btnBuscar, c);

        // Apartado del resultado
        c.gridx = 0; 
        c.gridy = 3; 
        c.gridwidth = 2;
        lblResultado = new JLabel("", SwingConstants.CENTER);
        lblResultado.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        add(lblResultado, c);

        // Linea que realiza una separacion (solamente es visual)
        c.gridx = 0; 
        c.gridy = 4; 
        c.gridwidth = 2;
        separador = new JSeparator(SwingConstants.HORIZONTAL);
        separador.setVisible(false);
        add(separador, c);

        // Campos del Libro (no modificables)
        c.gridwidth = 1;

        lblTitulo = crearLabel("Título:", 5); 
        tituloTF  = crearTextField(5, 1);

        lblAutor = crearLabel("Autor:", 6);   
        autorTF  = crearTextField(6, 1);

        lblGenero = crearLabel("Género:", 7); 
        generoTF  = crearTextField(7, 1);

        c.gridx = 0; 
        c.gridy = 8;
        lblEdicion = new JLabel("Edición:");
        lblEdicion.setVisible(false);
        add(lblEdicion, c);
        
        c.gridx = 1; 
        c.gridy = 8;
        edicionTF = new JEnteroField("");
        edicionTF.setVisible(false);
        add(edicionTF, c);

        lblEditorial = crearLabel("Editorial:", 9); 
        editorialTF  = crearTextField(9, 1);

        c.gridx = 0; 
        c.gridy = 10;
        lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setVisible(false);
        add(lblCantidad, c);
        
        c.gridx = 1; 
        c.gridy = 10;
        cantidadTF = new JEnteroField("");
        cantidadTF.setVisible(false);
        add(cantidadTF, c);

        // Apartado del boton Guardar
        c.gridx = 0; c.gridy = 11; c.gridwidth = 2;
        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(Color.RED);
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);
        btnEliminar.setBorderPainted(false);
        btnEliminar.setBorder(new EmptyBorder(10, 22, 10, 22));
        btnEliminar.setOpaque(true);
        btnEliminar.setVisible(false);
        add(btnEliminar, c);

        // Escuchadores
        btnBuscar.addActionListener(this);
        btnEliminar.addActionListener(this);
    }

    // Metodo que sirve para verificar si el libro a eliminar existe.
    private void buscarLibro() {
        String idBuscado = idBuscarTF.getText().trim();

        if (idBuscado.isEmpty()) {
            lblResultado.setText("Por favor ingresa un ID.");
            lblResultado.setForeground(Color.RED);
            return;
        }

        // Buscar en el ArrayList del controlador
        int indice = -1;
        for (int i = 0; i < ControladorLibros.getLibros().size(); i++) {
            if (ControladorLibros.getLibros().get(i).getIdLibro().equals(idBuscado)) {
                indice = i;
                break;
            }
        }

        // Si no se encuentra se muestra un mensaje y los campos se dejan ocultos.
        if (indice == -1) {
            lblResultado.setText("No se encontró ningún libro con ese ID.");
            lblResultado.setForeground(Color.RED);
            ocultarCamposEdicion();
        } else {
            // En caso de encorearse se muestra un mensaje del libro encontrado y se mostraran los campos de edicion (que no se pueden modificar)
            libroEncontrado  = ControladorLibros.getLibros().get(indice);
            indiceEncontrado = indice;
            lblResultado.setText("Libro encontrado: " + libroEncontrado.getTitulo());
            lblResultado.setForeground(new Color(25, 120, 80));
            mostrarCamposEdicion();
        }
    }

    // Metodo que elimina el libro del ArrayList contenido en el controlador
    private void eliminarLibro() {
        ControladorLibros.eliminarLibro(indiceEncontrado);

        // Una vez eliminado se muestra un mensaje de exito.
        JOptionPane.showMessageDialog(null, "¡Libro eliminado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    // Muestra los atributos del libro en campos de texto que no se pueden modificar
    private void mostrarCamposEdicion() {
        tituloTF.setText(libroEncontrado.getTitulo());
        tituloTF.setEditable(false);
        autorTF.setText(libroEncontrado.getAutor());
        autorTF.setEditable(false);
        generoTF.setText(libroEncontrado.getGenero());
        generoTF.setEditable(false);
        edicionTF.setText(String.valueOf(libroEncontrado.getEdicion()));
        edicionTF.setEditable(false);
        editorialTF.setText(libroEncontrado.getEditorial());
        editorialTF.setEditable(false);
        cantidadTF.setText(String.valueOf(libroEncontrado.getCantidad()));
        cantidadTF.setEditable(false);

        // Permite la visibilidad de cada una de las etiquetas junto a sus campos
        separador.setVisible(true);
        lblTitulo.setVisible(true);    tituloTF.setVisible(true);
        lblAutor.setVisible(true);     autorTF.setVisible(true);
        lblGenero.setVisible(true);    generoTF.setVisible(true);
        lblEdicion.setVisible(true);   edicionTF.setVisible(true);
        lblEditorial.setVisible(true); editorialTF.setVisible(true);
        lblCantidad.setVisible(true);  cantidadTF.setVisible(true);
        btnEliminar.setVisible(true);

        // Para volver a cargar los componentes
        revalidate();
        repaint();
    }

    // Oculta los campos hasta que se encuentre un libro
    private void ocultarCamposEdicion() {
        separador.setVisible(false);
        lblTitulo.setVisible(false);    tituloTF.setVisible(false);
        lblAutor.setVisible(false);     autorTF.setVisible(false);
        lblGenero.setVisible(false);    generoTF.setVisible(false);
        lblEdicion.setVisible(false);   edicionTF.setVisible(false);
        lblEditorial.setVisible(false); editorialTF.setVisible(false);
        lblCantidad.setVisible(false);  cantidadTF.setVisible(false);
        btnEliminar.setVisible(false);

        // Igualmente recarga el componente para ocultar los campos
        revalidate();
        repaint();
    }

    // Metodo para evitar la repeticion de codigo en la generacion de etiquetas
    private JLabel crearLabel(String texto, int fila) {
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(7, 5, 7, 5);
        c.gridx = 0; 
        c.gridy = fila; 
        c.gridwidth = 1;
        JLabel lbl = new JLabel(texto);
        lbl.setVisible(false);
        add(lbl, c);
        return lbl;
    }

    // Metodo para evitar la repeticion de codigo en la generacion de campos de texto
    private JTextField crearTextField(int fila, int col) {
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(7, 5, 7, 5);
        c.gridx = col; 
        c.gridy = fila; 
        c.gridwidth = 1;
        JTextField tf = new JTextField();
        tf.setVisible(false);
        add(tf, c);
        return tf;
    }

    // Escuchador
    @Override
    public void actionPerformed(ActionEvent e) {
        // Si se presiona el boton buscar se realiza la busqueda
        if(e.getSource() == btnBuscar) {
            buscarLibro();
        }

        // Si la busqueda es exitosa y se muestran los componentes, al presionar el boton eliminar se eliminara el Libro.
        if(e.getSource() == btnEliminar) {
            eliminarLibro();
        }
    }
}

