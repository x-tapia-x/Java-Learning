package ejemplos.controles.jspinner;

import javax.swing.*;    

public class Ejem_04_JSpinner {  
    public static void main(String[] args) {    
        // Crear el marco
        JFrame f = new JFrame("Ejemplo de JSpinner con Lista");    

        // Definir el modelo del JSpinner con una lista de valores
        String[] diasSemana = { "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo" };  
        SpinnerModel listModel = new SpinnerListModel(diasSemana);  
        JSpinner spinner = new JSpinner(listModel);   

        // Establecer el tamaño y agregar el JSpinner al marco
        spinner.setBounds(100, 100, 100, 30);    
        f.add(spinner);    

        // Configurar el marco
        f.setSize(300, 300);    
        f.setLayout(null);    
        f.setVisible(true);  
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}