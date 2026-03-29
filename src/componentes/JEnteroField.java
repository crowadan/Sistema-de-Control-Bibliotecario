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

import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class JEnteroField extends JTextField implements KeyListener {
    private int length;
    private String actualizado;

    public JEnteroField(int length) {
        super(length);
        this.length = length;
        setPreferredSize(new Dimension(400, 20));
        addKeyListener(this);
    }
    
      public JEnteroField(String nombre) {
        super(nombre);
   
        setPreferredSize(new Dimension(400, 20));
        addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        if(!(Character.isDigit(e.getKeyChar()))) {
            e.consume();
        }

        if(e.getKeyChar() == '-') {
            if(this.getText().charAt(0) == '-') {
                return;
            } else {
                actualizado = "-" + this.getText();
                this.setText(actualizado);
            }
        }

        if (e.getKeyChar() == '+') {
            actualizado = "";
            for(int i = 0; i < this.getText().length(); i ++) {
                if (!(getText().charAt(i) == '-')) {
                    actualizado += "" + this.getText().charAt(i);
                }
            }
            setText(actualizado);
        }

        if (e.isControlDown()) {
            if(e.getKeyChar() == 'V' || e.getKeyChar() == 'C') {
                return;
            }
        }

        if(Character.isSpaceChar(e.getKeyChar())) {
            JOptionPane.showMessageDialog(null, "Error, no se permiten espacios","Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
