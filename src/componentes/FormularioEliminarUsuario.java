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

import controlador.ControladorUsuarios;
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
import modelo.Usuario;

// Clase que tiene un Formulario contenido en un Panel cuya funcionalidad es mostrar un campo en el cual se pueda ingresar un ID
// de un usuario para su localizacion y eliminacion
public class FormularioEliminarUsuario extends JPanel implements ActionListener{
    // Atributos de la clase (componentes que tiene)
    private JLabel lblBuscar, lblResultado;
    private JTextField idBuscarTF;
    private JButton btnBuscar;
    private JLabel lblNombre, lblApellido, lblCorreo, lblTelefono, lblTipo;
    private JTextField nombreTF, apellidoTF, correoTF, tipoTF;
    private JEnteroField telefonoTF;
    private JButton btnEliminar;
    private JSeparator separador;
    private Usuario usuarioEncontrado;   // el objeto que se está editando
    private int indiceEncontrado;    // su posición en el ArrayList

    public FormularioEliminarUsuario() {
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
        JLabel subtitulo = new JLabel("Buscar usuario por ID", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        subtitulo.setForeground(new Color(25, 60, 115));
        add(subtitulo, c);

        // Apartado del ID del Libro
        c.gridx = 0; 
        c.gridy = 1; 
        c.gridwidth = 1;
        lblBuscar = new JLabel("ID del usuario:");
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

        // Campos del Usuario (no modificables)
        c.gridwidth = 1;

        
        lblNombre = crearLabel("Nombre:", 5); 
        nombreTF  = crearTextField(5, 1);

        lblApellido = crearLabel("Apellido:", 6);   
        apellidoTF  = crearTextField(6, 1);

        lblCorreo = crearLabel("Correo:", 7); 
        correoTF  = crearTextField(7, 1);

        c.gridx = 0; 
        c.gridy = 8;
        lblTelefono = new JLabel("Telefono:");
        lblTelefono.setVisible(false);
        add(lblTelefono, c);
        
        c.gridx = 1; 
        c.gridy = 8;
        telefonoTF = new JEnteroField("");
        telefonoTF.setVisible(false);
        add(telefonoTF, c);

        lblTipo = crearLabel("Tipo:", 9); 
        tipoTF  = crearTextField(9, 1);


        // Apartado del boton Guardar
        c.gridx = 0; 
        c.gridy = 10; 
        c.gridwidth = 2;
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

    // Metodo que sirve para verificar si el usuario a eliminar existe.
    private void buscarUsuario() {
        String idBuscado = idBuscarTF.getText().trim();

        if (idBuscado.isEmpty()) {
            lblResultado.setText("Por favor ingresa un ID.");
            lblResultado.setForeground(Color.RED);
            return;
        }

        // Buscar en el ArrayList del controlador
        int indice = -1;
        for (int i = 0; i < ControladorUsuarios.getUsuarios().size(); i++) {
            if (ControladorUsuarios.getUsuarios().get(i).getId().equals(idBuscado)) {
                indice = i;
                break;
            }
        }

        // Si no se encuentra se muestra un mensaje y los campos se dejan ocultos.
        if (indice == -1) {
            lblResultado.setText("No se encontró ningún usuario con ese ID.");
            lblResultado.setForeground(Color.RED);
            ocultarCamposEdicion();
        } else {
            // En caso de encorearse se muestra un mensaje del libro encontrado y se mostraran los campos de edicion (que no se pueden modificar)
            usuarioEncontrado  = ControladorUsuarios.getUsuarios().get(indice);
            indiceEncontrado = indice;
            lblResultado.setText("Usuario encontrado: " + usuarioEncontrado.getNombre());
            lblResultado.setForeground(new Color(25, 120, 80));
            mostrarCamposEdicion();
        }
    }
    // Metodo que elimina el usuario del ArrayList contenido en el controlador
    private void eliminarUsuario() {
        ControladorUsuarios.eliminarUsuario(indiceEncontrado);

        // Una vez eliminado se muestra un mensaje de exito.
        JOptionPane.showMessageDialog(null,
            "¡Usuario eliminado exitosamente!",
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);
    }

    // Muestra los atributos del usuario en campos de texto que no se pueden modificar
    private void mostrarCamposEdicion() {
        nombreTF.setText(usuarioEncontrado.getNombre());
        nombreTF.setEditable(false);
        apellidoTF.setText(usuarioEncontrado.getApellido());
        apellidoTF.setEditable(false);
        correoTF.setText(usuarioEncontrado.getCorreo());
        correoTF.setEditable(false);
        telefonoTF.setText(String.valueOf(usuarioEncontrado.getTelefono()));
        telefonoTF.setEditable(false);
        tipoTF.setText(usuarioEncontrado.getTipo());
        tipoTF.setEditable(false);

        // Permite la visibilidad de cada una de las etiquetas junto a sus campos
        separador.setVisible(true);
        lblNombre.setVisible(true);    nombreTF.setVisible(true);
        lblApellido.setVisible(true);     apellidoTF.setVisible(true);
        lblCorreo.setVisible(true);    correoTF.setVisible(true);
        lblTelefono.setVisible(true);   telefonoTF.setVisible(true);
        lblTipo.setVisible(true); tipoTF.setVisible(true);
        btnEliminar.setVisible(true);

        // Para volver a cargar los componentes
        revalidate();
        repaint();
    }

    // Oculta los campos hasta que se encuentre un libro
    private void ocultarCamposEdicion() {
        separador.setVisible(false);
        separador.setVisible(false);
        lblNombre.setVisible(false);    nombreTF.setVisible(false);
        lblApellido.setVisible(false);     apellidoTF.setVisible(false);
        lblCorreo.setVisible(false);    correoTF.setVisible(false);
        lblTelefono.setVisible(false);   telefonoTF.setVisible(false);
        lblTipo.setVisible(false); tipoTF.setVisible(false);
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
            buscarUsuario();
        }

        // Si la busqueda es exitosa y se muestran los componentes, al presionar el boton eliminar se eliminara el Libro.
        if(e.getSource() == btnEliminar) {
            eliminarUsuario();
        }
    }
}