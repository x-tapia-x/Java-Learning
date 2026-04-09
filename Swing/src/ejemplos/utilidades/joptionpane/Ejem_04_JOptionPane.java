package ejemplos.utilidades.joptionpane;

import javax.swing.*;  
import java.awt.event.*;  

public class Ejem_04_JOptionPane extends WindowAdapter {  
    JFrame frame;  

    Ejem_04_JOptionPane() {  
        frame = new JFrame();   
        frame.addWindowListener(this);  
        frame.setSize(300, 300);  
        frame.setLayout(null);  
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);  
        frame.setVisible(true);  
    }  

    public void windowClosing(WindowEvent e) {  
        int opcion = JOptionPane.showConfirmDialog(frame, "¿Estás seguro de que quieres salir?");  
        if (opcion == JOptionPane.YES_OPTION) {  
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
        }  
    }  

    public static void main(String[] args) {  
        new Ejem_04_JOptionPane();  
    }     
}
