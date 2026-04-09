package ejemplos.utilidades.joptionpane;

import javax.swing.*;  

public class Ejem_03_JOptionPane {  
    JFrame frame;  

    Ejem_03_JOptionPane() {  
        frame = new JFrame();  
        String nombre = JOptionPane.showInputDialog(frame, "Introduce tu nombre");  
        JOptionPane.showMessageDialog(frame, "Hola " + nombre + ", bienvenido!");  
    }  

    public static void main(String[] args) {  
        new Ejem_03_JOptionPane();  
    }  
}