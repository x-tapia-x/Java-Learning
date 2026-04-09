package ejemplos.basicos.swing;

import javax.swing.*;  
import java.awt.*;  

public class Ejem_04_Swing {  
    JFrame frame;  

    Ejem_04_Swing() {  
        frame = new JFrame();  

        // Usar FlowLayout para organizar los botones
        frame.setLayout(new FlowLayout());  

        // Añadir botones
        frame.add(new JButton("Botón 1"));  
        frame.add(new JButton("Botón 2"));  
        frame.add(new JButton("Botón 3"));  

        // Configuración del JFrame
        frame.setSize(300, 200);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_04_Swing();  
    }  
}
