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

import java.io.*;

import modelo.Libro;
import modelo.Usuario;
import modelo.Prestamo;
import javax.swing.*;

// Controlador de archivos que permite el guardado de los objetos de los demas controladores en archivos txt
public class ControladorArchivos {

    // Metodo para recuperar los objetos del arreglo del Controlador de Libros y guardarlos en un archivo txt.
    public void guardarLibros() {
        try {
            FileWriter archivo = new FileWriter("libros.txt");
            BufferedWriter bw = new BufferedWriter(archivo);

            for (Libro l : ControladorLibros.getLibros()) {
                bw.write(l.toString());
                bw.newLine();
            }

            bw.close(); // ← también faltaba cerrar el writer en tu versión original

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Ocurrió un error al guardar los libros :(", "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Metodo que lee el archivo txt y carga los objetos en el arreglo del Controlador de Libros
    public void cargarLibros() {
        try (BufferedReader br = new BufferedReader(new FileReader("libros.txt"))) {

            String linea;
            ControladorLibros.getLibros().clear();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");

                Libro libro = new Libro(
                        datos[0].trim(),                    // idLibro
                        datos[1].trim(),                    // titulo
                        datos[2].trim(),                    // autor
                        datos[3].trim(),                    // genero
                        Integer.parseInt(datos[4].trim()),  // edicion
                        datos[5].trim(),                    // editorial
                        Integer.parseInt(datos[6].trim()),  // cantidad
                        Integer.parseInt(datos[7].trim())   // disponibles
                );
                ControladorLibros.getLibros().add(libro);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error al cargar los libros :(", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Metodo para recuperar los objetos del arreglo del Controlador de Usuarios y guardarlos en un archivo txt.
    public void guardarUsuarios() {
        try {
            FileWriter archivo = new FileWriter("usuarios.txt");
            BufferedWriter bw = new BufferedWriter(archivo);

            for (Usuario u : ControladorUsuarios.getUsuarios()) {
                bw.write(u.toString());
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error al guardar los usuarios :(", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Metodo que lee el archivo txt y carga los objetos en el arreglo del Controlador de Usuarios
    public void cargarUsuarios() {
        try (BufferedReader br = new BufferedReader(new FileReader("usuarios.txt"))) {

            String linea;
            ControladorUsuarios.getUsuarios().clear();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");

                Usuario usuario = new Usuario(
                        datos[0].trim(),                    // id
                        datos[1].trim(),                    // nombre
                        datos[2].trim(),                    // apellido
                        datos[3].trim(),                    // correo
                        datos[4].trim(),                    // telefono
                        datos[5].trim(),                    // tipo
                        Integer.parseInt(datos[6].trim())   // prestamosActivos
                );

                ControladorUsuarios.getUsuarios().add(usuario);
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Ocurrió un error al cargar los usuarios :(", "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Metodo para recuperar los objetos del arreglo del Controlador de Prestamos y guardarlos en un archivo txt.
    public void guardarPrestamos() {
        try {
            FileWriter archivo = new FileWriter("prestamos.txt");
            BufferedWriter bw = new BufferedWriter(archivo);

            for (Prestamo p : ControladorPrestamos.getPrestamos()) {
                bw.write(p.toString());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error al guardar los préstamos :(", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Metodo que lee el archivo txt y carga los objetos en el arreglo del Controlador de Prestamos
    public void cargarPrestamos() {
        try (BufferedReader br = new BufferedReader(new FileReader("prestamos.txt"))) {

            String linea;
            ControladorPrestamos.getPrestamos().clear();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");

                // Usa el constructor de 9 parámetros que carga desde archivo
                Prestamo prestamo = new Prestamo(
                        datos[0].trim(), // idPrestamo
                        datos[1].trim(), // idUsuario
                        datos[2].trim(), // idLibro
                        datos[3].trim(), // nombreUsuario
                        datos[4].trim(), // tituloLibro
                        datos[8].trim(), // estado
                        datos[5].trim(), // fechaPrestamo
                        datos[6].trim(), // fechaDevolucion
                        datos[7].trim()  // fechaDevolucionReal
                );

                ControladorPrestamos.getPrestamos().add(prestamo);
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Ocurrió un error al cargar los préstamos :(", "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Metodo que invoca los demas metodos para guardar todos los arreglos en sus correspondientes archivos txt.
    public void guardarTodo() {
        guardarLibros();
        guardarUsuarios();
        guardarPrestamos();
        // Si el guardado es exitoso lanza un mensaje
        JOptionPane.showMessageDialog(null,"Datos guardados exitosamente!");
    }

    // Metodo para cargar todos los datos de los archivos txt en los arreglos de los controladores.
    public void cargarTodo(){
        cargarLibros();
        cargarUsuarios();
        cargarPrestamos();
        // Si la carga es exitosa lanza un mensaje
        JOptionPane.showMessageDialog(null, "Datos cargados correctamente");
    }
}