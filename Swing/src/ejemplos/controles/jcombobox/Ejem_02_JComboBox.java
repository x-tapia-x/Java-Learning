package ejemplos.controles.jcombobox;

import javax.swing.*;    
import java.awt.event.*;    

public class Ejem_02_JComboBox {    
    JFrame frame;    

    Ejem_02_JComboBox() {    
        frame = new JFrame("Ejemplo de JComboBox con ActionListener");   

        final JLabel etiqueta = new JLabel();          
        etiqueta.setHorizontalAlignment(JLabel.CENTER);  
        etiqueta.setSize(400, 100);  

        JButton boton = new JButton("Mostrar");  
        boton.setBounds(200, 100, 90, 20);  

        String[] lenguajes = {"C", "C++", "C#", "Java", "PHP"};        
        final JComboBox<String> comboBox = new JComboBox<>(lenguajes);    
        comboBox.setBounds(50, 100, 100, 20);    

        frame.add(comboBox);  
        frame.add(etiqueta);  
        frame.add(boton);    

        frame.setLayout(null);    
        frame.setSize(400, 400);    
        frame.setVisible(true);       

        boton.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e) {       
                String data = "Lenguaje seleccionado: " + comboBox.getItemAt(comboBox.getSelectedIndex());  
                etiqueta.setText(data);  
            }  
        });           
    }    

    public static void main(String[] args) {    
        new Ejem_02_JComboBox();         
    }    
}
