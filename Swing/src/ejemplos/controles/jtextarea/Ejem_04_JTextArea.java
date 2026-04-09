package ejemplos.controles.jtextarea;

import javax.swing.*;  
import java.awt.*;  

public class Ejem_04_JTextArea {  
    public static void main(String[] args) {  
        JFrame frame = new JFrame("Cambiar Fuente en JTextArea");  
        JTextArea areaTexto = new JTextArea("Texto con fuente personalizada");  
        areaTexto.setBounds(50, 50, 300, 200);  

        // Cambiar la fuente del área de texto
        Font fuentePersonalizada = new Font("Serif", Font.ITALIC, 16);  
        areaTexto.setFont(fuentePersonalizada);  

        frame.add(areaTexto);  
        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  
}