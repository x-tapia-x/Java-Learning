package ejemplos.controles.jcombobox;

import javax.swing.*;    
import java.awt.event.*;    

public class Ejem_04_JComboBox {    
    JFrame frame;    

    Ejem_04_JComboBox() {    
        frame = new JFrame("JComboBox Editable");   

        final JLabel etiqueta = new JLabel("Selecciona o escribe tu opción");          
        etiqueta.setHorizontalAlignment(JLabel.CENTER);  
        etiqueta.setSize(400, 100);  

        String[] opciones = {"Opción 1", "Opción 2", "Opción 3"};        
        final JComboBox<String> comboBox = new JComboBox<>(opciones);    
        comboBox.setBounds(50, 100, 150, 30);    

        comboBox.setEditable(true);  // Hacer que el JComboBox sea editable

        JButton botonMostrar = new JButton("Mostrar");  
        botonMostrar.setBounds(220, 100, 100, 30);  

        frame.add(comboBox);  
        frame.add(etiqueta);  
        frame.add(botonMostrar);    

        frame.setLayout(null);    
        frame.setSize(400, 300);    
        frame.setVisible(true);       

        botonMostrar.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e) {       
                String seleccion = "Opción seleccionada o ingresada: " + comboBox.getSelectedItem();  
                etiqueta.setText(seleccion);  
            }  
        });           
    }    

    public static void main(String[] args) {    
        new Ejem_04_JComboBox();         
    }    
}
