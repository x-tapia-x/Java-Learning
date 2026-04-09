package ejemplos.controles.jtextfield;

import javax.swing.*;  

public class Ejem_01_JTextField {  
    public static void main(String[] args) {  
        JFrame frame = new JFrame("Ejemplo de JTextField");  
        JTextField campo1, campo2;  

        campo1 = new JTextField("Bienvenido a Java.");  
        campo1.setBounds(50, 100, 200, 30);  

        campo2 = new JTextField("Tutorial de Swing");  
        campo2.setBounds(50, 150, 200, 30);  

        frame.add(campo1);  
        frame.add(campo2);  

        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  
}
