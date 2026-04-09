package ejemplos.contenedores.jscrollpane;

import java.awt.*;
import javax.swing.*;

public class Ejem_03_JScrollPane {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Desplazar Componente Personalizado");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Crear un JPanel grande con botones
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(800, 800));
        panel.setLayout(new GridLayout(20, 20));

        for (int i = 1; i <= 400; i++) {
            panel.add(new JButton("Botón " + i));
        }

        // Crear JScrollPane para desplazar el panel
        JScrollPane scrollPane = new JScrollPane(panel);
        frame.add(scrollPane);

        frame.setVisible(true);
    }
}