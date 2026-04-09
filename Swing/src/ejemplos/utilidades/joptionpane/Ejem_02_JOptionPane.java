package ejemplos.utilidades.joptionpane;

import javax.swing.*;  

public class Ejem_02_JOptionPane {  
    JFrame frame;  

    Ejem_02_JOptionPane() {  
        frame = new JFrame();  
        JOptionPane.showMessageDialog(frame, "Actualización realizada con éxito.", "Advertencia", JOptionPane.WARNING_MESSAGE);  
    }  

    public static void main(String[] args) {  
        new Ejem_02_JOptionPane();  
    }  
}