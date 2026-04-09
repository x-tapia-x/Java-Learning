package ejemplos.menus.jseparator;

import javax.swing.*;    
import java.awt.*;  

public class Ejem_02_JSeparator {    
    public static void main(String args[]) {  
        JFrame frame = new JFrame("Ejemplo de JSeparator en Frame");      

        // Configurar el layout del frame
        frame.setLayout(new GridLayout(0, 1));  

        // Crear etiquetas
        JLabel label1 = new JLabel("Encima del Separador");  
        JLabel label2 = new JLabel("Debajo del Separador");  

        // Crear el separador
        JSeparator separator = new JSeparator();  

        // Añadir componentes al frame
        frame.add(label1);  
        frame.add(separator);  
        frame.add(label2);  

        // Configurar el frame
        frame.setSize(400, 150);  
        frame.setVisible(true);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
