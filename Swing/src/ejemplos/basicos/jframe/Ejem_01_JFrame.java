package ejemplos.basicos.jframe;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Ejem_01_JFrame {
    public static void main(String s[]) {
        // Crear un nuevo JFrame
        JFrame frame = new JFrame("Ejemplo JFrame");

        // Crear un JPanel con layout de flujo
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // Crear una etiqueta y un botón
        JLabel label = new JLabel("Etiqueta en JFrame");
        JButton button = new JButton("Botón");

        // Añadir componentes al panel
        panel.add(label);
        panel.add(button);

        // Añadir el panel al JFrame
        frame.add(panel);

        // Configurar el JFrame
        frame.setSize(300, 200);  // Establecer tamaño del JFrame
        frame.setLocationRelativeTo(null);  // Centrar la ventana
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Finalizar al cerrar
        frame.setVisible(true);  // Hacer visible la ventana
    }
}
