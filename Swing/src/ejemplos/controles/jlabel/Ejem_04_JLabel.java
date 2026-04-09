package ejemplos.controles.jlabel;

import javax.swing.*;  

public class Ejem_04_JLabel {  
    public static void main(String[] args) {  
        JFrame frame = new JFrame("Ejemplo de Alineación de JLabel");  
        JLabel etiqueta = new JLabel("Texto Alineado al Centro", SwingConstants.CENTER);  
        etiqueta.setBounds(50, 100, 200, 30);  

        frame.add(etiqueta);  

        frame.setSize(300, 300);  
        frame.setLayout(null);  
        frame.setVisible(true);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}
