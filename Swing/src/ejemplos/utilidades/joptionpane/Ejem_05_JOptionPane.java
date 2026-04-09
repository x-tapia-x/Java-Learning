package ejemplos.utilidades.joptionpane;

import javax.swing.*;  

public class Ejem_05_JOptionPane {  
    JFrame frame;  

    Ejem_05_JOptionPane() {  
        frame = new JFrame();  
        Object[] opciones = { "Aceptar", "Rechazar", "Pensarlo" };  
        int seleccion = JOptionPane.showOptionDialog(frame, 
                "¿Aceptas los términos?", 
                "Selección Personalizada", 
                JOptionPane.YES_NO_CANCEL_OPTION, 
                JOptionPane.QUESTION_MESSAGE, 
                null, 
                opciones, 
                opciones[2]);  

        if (seleccion == 0) {
            JOptionPane.showMessageDialog(frame, "Has aceptado los términos.");
        } else if (seleccion == 1) {
            JOptionPane.showMessageDialog(frame, "Has rechazado los términos.");
        } else {
            JOptionPane.showMessageDialog(frame, "Estás pensándolo.");
        }
    }  

    public static void main(String[] args) {  
        new Ejem_05_JOptionPane();  
    }  
}