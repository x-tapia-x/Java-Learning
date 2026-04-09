package ejemplos.controles.jtextfield;

import javax.swing.*;  
import java.awt.*;  

public class Ejem_03_JTextField {  
    public static void main(String[] args) {  
        JFrame frame = new JFrame("Ejemplo de JTextField con Fuente");  
        JTextField campoTexto = new JTextField("Texto con fuente personalizada");  
        campoTexto.setBounds(50, 100, 250, 30);  

        // Cambiar la fuente del campo de texto
        Font nuevaFuente = new Font("Serif", Font.BOLD, 16);  
        campoTexto.setFont(nuevaFuente);  

        frame.add(campoTexto);  
        frame.setSize(400, 300);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  
}
