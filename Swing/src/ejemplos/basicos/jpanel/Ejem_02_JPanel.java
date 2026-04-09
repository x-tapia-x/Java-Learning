package ejemplos.basicos.jpanel;

import javax.swing.*;  
import java.awt.*;  

public class Ejem_02_JPanel {  
    Ejem_02_JPanel() {  
        // Crear el marco principal
        JFrame frame = new JFrame("Ejemplo con GridLayout");    

        // Crear el panel con GridLayout de 2x2
        JPanel panel = new JPanel(new GridLayout(2, 2));  
        panel.setBackground(Color.CYAN);  

        // Crear y añadir botones al panel
        panel.add(new JButton("Botón 1"));  
        panel.add(new JButton("Botón 2"));  
        panel.add(new JButton("Botón 3"));  
        panel.add(new JButton("Botón 4"));  

        // Añadir el panel al marco
        frame.add(panel);  

        // Configurar el marco
        frame.setSize(400, 400);    
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
        frame.setVisible(true);    
    }  

    public static void main(String[] args) {  
        new Ejem_02_JPanel();  
    }  
}