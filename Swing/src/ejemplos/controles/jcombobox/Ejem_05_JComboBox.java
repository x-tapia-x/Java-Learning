package ejemplos.controles.jcombobox;

import javax.swing.*;    
import java.awt.event.*;    

public class Ejem_05_JComboBox {    
    JFrame frame;    

    Ejem_05_JComboBox() {    
        frame = new JFrame("Eliminar Ítem de JComboBox");   

        final JLabel etiqueta = new JLabel("Selecciona y elimina un ítem");          
        etiqueta.setHorizontalAlignment(JLabel.CENTER);  
        etiqueta.setSize(400, 100);  

        final JComboBox<String> comboBox = new JComboBox<>(new String[]{"Ítem 1", "Ítem 2", "Ítem 3"});    
        comboBox.setBounds(50, 100, 150, 30);    

        JButton botonEliminar = new JButton("Eliminar Ítem");  
        botonEliminar.setBounds(220, 100, 130, 30);  

        frame.add(comboBox);  
        frame.add(etiqueta);  
        frame.add(botonEliminar);    

        frame.setLayout(null);    
        frame.setSize(400, 300);    
        frame.setVisible(true);       

        botonEliminar.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e) {       
                if (comboBox.getItemCount() > 0) {
                    comboBox.removeItemAt(comboBox.getSelectedIndex());  
                    etiqueta.setText("Ítem eliminado.");
                } else {
                    etiqueta.setText("No hay ítems para eliminar.");
                }
            }  
        });           
    }    

    public static void main(String[] args) {    
        new Ejem_05_JComboBox();         
    }    
}
