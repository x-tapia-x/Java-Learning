package ejemplos.controles.jspinner;

import javax.swing.*;    
import java.text.SimpleDateFormat;  
import java.util.Calendar;  

public class Ejem_03_JSpinner {  
    public static void main(String[] args) {    
        // Crear el marco
        JFrame f = new JFrame("Ejemplo de JSpinner con Fechas");    

        // Definir el modelo del JSpinner con fechas
        SpinnerDateModel dateModel = new SpinnerDateModel(); // Modelo para fechas
        JSpinner spinner = new JSpinner(dateModel);   

        // Configurar el editor del JSpinner para mostrar las fechas en un formato específico
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spinner, "dd/MM/yyyy");
        spinner.setEditor(editor);

        // Establecer el tamaño y agregar el JSpinner al marco
        spinner.setBounds(100, 100, 150, 30);    
        f.add(spinner);    

        // Configurar el marco
        f.setSize(400, 400);    
        f.setLayout(null);    
        f.setVisible(true);  
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}