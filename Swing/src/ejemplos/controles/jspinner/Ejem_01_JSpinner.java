package ejemplos.controles.jspinner;

import javax.swing.*;    

public class Ejem_01_JSpinner {  
    public static void main(String[] args) {    
        // Crear el marco
        JFrame f = new JFrame("Ejemplo Básico de JSpinner");    

        // Definir el modelo del JSpinner
        SpinnerModel value = new SpinnerNumberModel(5, 0, 10, 1); // valor inicial, min, max, paso

        // Crear el JSpinner
        JSpinner spinner = new JSpinner(value);   
        spinner.setBounds(100, 100, 50, 30);    

        // Agregar el JSpinner al marco
        f.add(spinner);    

        // Configurar el marco
        f.setSize(300, 300);    
        f.setLayout(null);    
        f.setVisible(true);     
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}