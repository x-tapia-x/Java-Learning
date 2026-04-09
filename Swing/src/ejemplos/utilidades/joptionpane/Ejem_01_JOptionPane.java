package ejemplos.utilidades.joptionpane;

import javax.swing.*;  

public class Ejem_01_JOptionPane {  
    JFrame frame;  

    Ejem_01_JOptionPane() {  
        frame = new JFrame();  
        JOptionPane.showMessageDialog(frame, "Hola, bienvenido a este tutorial de JOptionPane.");  
    }  

    public static void main(String[] args) {  
        new Ejem_01_JOptionPane();  
    }  
}