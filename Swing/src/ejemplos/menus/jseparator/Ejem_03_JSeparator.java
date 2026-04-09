package ejemplos.menus.jseparator;

import javax.swing.*;    
import java.awt.*;  

public class Ejem_03_JSeparator {    
    Ejem_03_JSeparator() {    
        JFrame frame = new JFrame("Ejemplo de Separador Vertical");    

        // Configurar el layout del frame
        frame.setLayout(new FlowLayout());    

        // Crear botones
        JButton btn1 = new JButton("Botón 1");    
        JButton btn2 = new JButton("Botón 2");    

        // Crear separador vertical
        JSeparator separator = new JSeparator(SwingConstants.VERTICAL);    
        separator.setPreferredSize(new Dimension(5, 40));  // Tamaño preferido del separador

        // Añadir componentes al frame
        frame.add(btn1);    
        frame.add(separator);    
        frame.add(btn2);    

        // Configurar el frame
        frame.setSize(300, 100);    
        frame.setVisible(true);    
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
    }

    public static void main(String args[]) {    
        new Ejem_03_JSeparator();    
    }
}
