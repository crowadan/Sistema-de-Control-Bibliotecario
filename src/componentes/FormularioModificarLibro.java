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

// Clase que proporciona un Panel Componente que incluye un formulario para la modificacion de Libros registrados.
public class FormularioModificarLibro extends JPanel implements ActionListener{
    // Atributos del formulario
    private JLabel lblBuscar, lblResultado;
    private JTextField idBuscarTF;
    private JButton btnBuscar;
    private JLabel lblTitulo, lblAutor, lblGenero, lblEdicion, lblEditorial, lblCantidad;
    private JTextField tituloTF, autorTF, generoTF, editorialTF;
    private JEnteroField edicionTF, cantidadTF;
    private JButton btnGuardar;
    private JSeparator separador;
    private Libro libroEncontrado;   // el objeto que se está editando
    private int indiceEncontrado;

    public FormularioModificarLibro() {
        crearFormulario();
    }

    // Metodo que crea el formulario e inicializa sus componentes
    private void crearFormulario() {
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(7, 5, 7, 5);

        // Seccion del subtitulo
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        JLabel subtitulo = new JLabel("Buscar libro por ID", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        subtitulo.setForeground(new Color(25, 60, 115));
        add(subtitulo, c);

        // Seccion del ID del libro
        c.gridx = 0; 
        c.gridy = 1; 
        c.gridwidth = 1;
        lblBuscar = new JLabel("ID del libro:");
        add(lblBuscar, c);

        c.gridx = 1; 
        c.gridy = 1;
        idBuscarTF = new JTextField();
        add(idBuscarTF, c);

        // Seccion del boton buscar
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

        // Seccion de la etiqueta que muestra el resultado de la busqueda
        c.gridx = 0; 
        c.gridy = 3; 
        c.gridwidth = 2;
        lblResultado = new JLabel("", SwingConstants.CENTER);
        lblResultado.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        add(lblResultado, c);

        // Seccion del separador (linea unicamente visual)
        c.gridx = 0; 
        c.gridy = 4; 
        c.gridwidth = 2;
        separador = new JSeparator(SwingConstants.HORIZONTAL);
        separador.setVisible(false);
        add(separador, c);

        // Seccion del formulario de modificacion
        c.gridwidth = 1;

        // Creacion de etiquetas y campos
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

        // Apartado del boton guardar
        c.gridx = 0; c.gridy = 11; c.gridwidth = 2;
        btnGuardar = new JButton("Guardar cambios");
        btnGuardar.setBackground(new Color(25, 120, 80));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setBorder(new EmptyBorder(10, 22, 10, 22));
        btnGuardar.setOpaque(true);
        btnGuardar.setVisible(false);
        add(btnGuardar, c);

        // Escuchadores
        btnBuscar.addActionListener(this);
        btnGuardar.addActionListener(this);
    }

    // Metodo para verificar si el libro a buscar existe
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

        // Si el indice del libro no existe se muestra en el mensaje de resultado
        if (indice == -1) {
            lblResultado.setText("No se encontró ningún libro con ese ID.");
            lblResultado.setForeground(Color.RED);
            ocultarCamposEdicion();
        } else {
            // Si se encuentra se indica el id y el titulo del libro encontrado (ademas de rellenar los campos con su informacion)
            libroEncontrado  = ControladorLibros.getLibros().get(indice);
            indiceEncontrado = indice;
            lblResultado.setText("Libro encontrado: " + libroEncontrado.getTitulo());
            lblResultado.setForeground(new Color(25, 120, 80));
            mostrarCamposEdicion();
        }
    }

    // Accion del boton Guardar que guarda los cambios de las modificaciones realizadas al libro
    private void guardarCambios() {
        if (tituloTF.getText().trim().isEmpty() || edicionTF.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor, completa todos los campos.");
            return;
        }

        // Crear libro actualizado conservando el mismo ID y disponibles
        Libro libroActualizado = new Libro(
            libroEncontrado.getIdLibro(),
            tituloTF.getText().trim(),
            autorTF.getText().trim(),
            generoTF.getText().trim(),
            Integer.parseInt(edicionTF.getText().trim()),
            editorialTF.getText().trim(),
            Integer.parseInt(cantidadTF.getText().trim())
        );

        // Conservar los disponibles actuales para no perder ese estado
        libroActualizado.setDisponibles(libroEncontrado.getDisponibles());

        //Pasando el libro actualizado al arreglo del controlador
        ControladorLibros.modificarLibro(indiceEncontrado, libroActualizado);

        // Mensaje de exito
        JOptionPane.showMessageDialog(null,
            "¡Libro actualizado exitosamente!",
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);
    }

    // Metodo que rellena los campos con los datos dl libro encontrado
    private void mostrarCamposEdicion() {
        tituloTF.setText(libroEncontrado.getTitulo());
        autorTF.setText(libroEncontrado.getAutor());
        generoTF.setText(libroEncontrado.getGenero());
        edicionTF.setText(String.valueOf(libroEncontrado.getEdicion()));
        editorialTF.setText(libroEncontrado.getEditorial());
        cantidadTF.setText(String.valueOf(libroEncontrado.getCantidad()));

        // Los vuelve visibles una vez localizado
        separador.setVisible(true);
        lblTitulo.setVisible(true);    tituloTF.setVisible(true);
        lblAutor.setVisible(true);     autorTF.setVisible(true);
        lblGenero.setVisible(true);    generoTF.setVisible(true);
        lblEdicion.setVisible(true);   edicionTF.setVisible(true);
        lblEditorial.setVisible(true); editorialTF.setVisible(true);
        lblCantidad.setVisible(true);  cantidadTF.setVisible(true);
        btnGuardar.setVisible(true);

        revalidate();
        repaint();
    }

    // Metodo para ocultar los campos mientras no se encuentre un libro a modificar.
    private void ocultarCamposEdicion() {
        separador.setVisible(false);
        lblTitulo.setVisible(false);    tituloTF.setVisible(false);
        lblAutor.setVisible(false);     autorTF.setVisible(false);
        lblGenero.setVisible(false);    generoTF.setVisible(false);
        lblEdicion.setVisible(false);   edicionTF.setVisible(false);
        lblEditorial.setVisible(false); editorialTF.setVisible(false);
        lblCantidad.setVisible(false);  cantidadTF.setVisible(false);
        btnGuardar.setVisible(false);

        revalidate();
        repaint();
    }

    // Metodo para crear etiquetas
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

    // Metodo para crear campos de texto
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
        // Si se presiona el boton buscar se reliza la busqueda del libros
        if(e.getSource() == btnBuscar) {
            buscarLibro();
        }

        // Al presionar el boton guardar, se actualiza el libro
        if(e.getSource() == btnGuardar) {
            guardarCambios();
        }
    }
}
