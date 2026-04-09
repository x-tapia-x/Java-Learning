package ejemplos.basicos.jcomponent;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JComponent;
import javax.swing.JFrame;

class MiJComponent extends JComponent {
    @Override
    public void paint(Graphics g) {
        g.setColor(Color.green);
        g.fillRect(30, 30, 100, 100);
    }
}

public class Ejem_01_JComponent {
    public static void main(String[] arguments) {
        // Crear un nuevo JComponent personalizado
        MiJComponent componente = new MiJComponent();

        // Crear el JFrame
        JFrame.setDefaultLookAndFeelDecorated(true);
        JFrame frame = new JFrame("Ejemplo JComponent");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Añadir el JComponent al JFrame
        frame.add(componente);
        frame.setVisible(true);
    }
}