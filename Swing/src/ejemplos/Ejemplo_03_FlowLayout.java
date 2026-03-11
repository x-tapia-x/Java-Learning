package ejemplos;
import javax.swing.*;  
import java.awt.*;  

public class Ejemplo_03_FlowLayout {  
    JFrame frame;  

    Ejemplo_03_FlowLayout() {  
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
        new Ejemplo_03_FlowLayout();  
    }  
}