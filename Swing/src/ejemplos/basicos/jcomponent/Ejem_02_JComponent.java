package ejemplos.basicos.jcomponent;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JComponent;
import javax.swing.JFrame;

class ComponentePersonalizado extends JComponent {
    @Override
    public void paint(Graphics g) {
        g.setColor(Color.blue);
        g.fillOval(50, 50, 150, 150); // Dibuja un óvalo azul
        g.setColor(Color.red);
        g.drawLine(50, 50, 200, 200); // Dibuja una línea roja
    }
}

public class Ejem_02_JComponent {
    public static void main(String[] args) {
        // Crear un componente personalizado
        ComponentePersonalizado componente = new ComponentePersonalizado();

        // Crear el JFrame
        JFrame frame = new JFrame("Componente Personalizado");
        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Añadir el componente al JFrame
        frame.add(componente);
        frame.setVisible(true);
    }
}