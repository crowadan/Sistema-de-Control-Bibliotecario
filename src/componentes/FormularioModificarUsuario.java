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

public class FormularioModificarUsuario extends JPanel implements ActionListener{
    // Aributos
    private JLabel lblBuscar, lblResultado;
    private JTextField idBuscarTF;
    private JButton btnBuscar;
    private JLabel lblNombre, lblApellido, lblCorreo, lblTelefono, lblTipo;
    private JTextField nombreTF, apellidoTF, correoTF, tipoTF;
    private JEnteroField telefonoTF;
    private JButton btnGuardar;
    private JSeparator separador;
    private Usuario usuarioEncontrado;   // el objeto que se está editando
    private int indiceEncontrado;    // su posición en el ArrayList

    public FormularioModificarUsuario() {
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
        JLabel subtitulo = new JLabel("Buscar usuario por ID", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        subtitulo.setForeground(new Color(25, 60, 115));
        add(subtitulo, c);

        // Seccion del ID del usuario
        c.gridx = 0; 
        c.gridy = 1; 
        c.gridwidth = 1;
        lblBuscar = new JLabel("ID del usuario:");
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


        // Apartado del boton guardar
        c.gridx = 0; 
        c.gridy = 10; 
        c.gridwidth = 2;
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
        // Si el indice del usuario no existe se muestra en el mensaje de resultado
        if (indice == -1) {
            lblResultado.setText("No se encontró ningún usuario con ese ID.");
            lblResultado.setForeground(Color.RED);
            ocultarCamposEdicion();
        } else {
            // Si se encuentra se indica el id y el nombre del usuario encontrado (ademas de rellenar los campos con su informacion)
            usuarioEncontrado  = ControladorUsuarios.getUsuarios().get(indice);
            indiceEncontrado = indice;
            lblResultado.setText("Usuario encontrado: " + usuarioEncontrado.getNombre());
            lblResultado.setForeground(new Color(25, 120, 80));
            mostrarCamposEdicion();
        }
    }

    // Accion del boton Guardar que guarda los cambios de las modificaciones realizadas al libro
    private void guardarCambios() {
        if (nombreTF.getText().trim().isEmpty() || apellidoTF.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor, completa todos los campos.");
            return;
        }

        // Crear libro actualizado conservando el mismo ID y disponibles
        Usuario usuarioActualizado = new Usuario(
            usuarioEncontrado.getId(),
            nombreTF.getText().trim(),
            apellidoTF.getText().trim(),
            correoTF.getText().trim(),
            telefonoTF.getText().trim(),
            tipoTF.getText().trim(),
            usuarioEncontrado.getPrestamosActivos()
        );

        //Pasando el usuario actualizado al arreglo del controlador
        ControladorUsuarios.modificarUsuario(indiceEncontrado, usuarioActualizado);

        // Mensaje de exito
        JOptionPane.showMessageDialog(null,
            "¡Usuario actualizado exitosamente!",
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);
    }

    // Metodo que rellena los campos con los datos del usuario encontrado
    private void mostrarCamposEdicion() {
        nombreTF.setText(usuarioEncontrado.getNombre());
        apellidoTF.setText(usuarioEncontrado.getApellido());
        correoTF.setText(usuarioEncontrado.getCorreo());
        telefonoTF.setText(String.valueOf(usuarioEncontrado.getTelefono()));
        tipoTF.setText(usuarioEncontrado.getTipo());

        // Los vuelve visibles una vez localizado
        separador.setVisible(true);
        lblNombre.setVisible(true);    nombreTF.setVisible(true);
        lblApellido.setVisible(true);     apellidoTF.setVisible(true);
        lblCorreo.setVisible(true);    correoTF.setVisible(true);
        lblTelefono.setVisible(true);   telefonoTF.setVisible(true);
        lblTipo.setVisible(true); tipoTF.setVisible(true);
        btnGuardar.setVisible(true);

        revalidate();
        repaint();
    }

    // Metodo para ocultar los campos mientras no se encuentre un libro a modificar.
    private void ocultarCamposEdicion() {
        separador.setVisible(false);
        separador.setVisible(false);
        lblNombre.setVisible(false);    nombreTF.setVisible(false);
        lblApellido.setVisible(false);     apellidoTF.setVisible(false);
        lblCorreo.setVisible(false);    correoTF.setVisible(false);
        lblTelefono.setVisible(false);   telefonoTF.setVisible(false);
        lblTipo.setVisible(false); tipoTF.setVisible(false);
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
        // Si se presiona el boton buscar se reliza la busqueda del usuario
        if(e.getSource() == btnBuscar) {
            buscarUsuario();
        }

        // Al presionar el boton guardar, se actualiza el usuario
        if(e.getSource() == btnGuardar) {
            guardarCambios();
        }
    }
}