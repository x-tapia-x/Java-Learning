package ejemplos.controles.jspinner;

import javax.swing.*;    
import javax.swing.event.*;  

public class Ejem_02_JSpinner {  
    public static void main(String[] args) {    
        // Crear el marco
        JFrame f = new JFrame("Ejemplo JSpinner con ChangeListener");    

        // Crear la etiqueta para mostrar el valor del JSpinner
        final JLabel label = new JLabel();            
        label.setHorizontalAlignment(JLabel.CENTER);    
        label.setSize(250, 100);    

        // Definir el modelo del JSpinner
        SpinnerModel value = new SpinnerNumberModel(5, 0, 10, 1); // valor inicial, min, max, paso

        // Crear el JSpinner
        JSpinner spinner = new JSpinner(value);   
        spinner.setBounds(100, 100, 50, 30);    

        // Agregar el JSpinner y la etiqueta al marco
        f.add(spinner);  
        f.add(label);  

        // Configurar el marco
        f.setSize(300, 300);    
        f.setLayout(null);    
        f.setVisible(true);     
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  

        // Añadir un ChangeListener al JSpinner
        spinner.addChangeListener(new ChangeListener() {  
            public void stateChanged(ChangeEvent e) {  
                // Actualizar la etiqueta con el valor actual del JSpinner
                label.setText("Valor: " + ((JSpinner) e.getSource()).getValue());  
            }  
        });  
    }  
}