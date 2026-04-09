package ejemplos.controles.jpasswordfield;

import javax.swing.*;    
import java.awt.event.*;  

public class Ejem_04_JPasswordField {  
    public static void main(String[] args) {    
        JFrame frame = new JFrame("Validación de JPasswordField");    
        final JLabel etiquetaResultado = new JLabel();            
        etiquetaResultado.setBounds(20, 150, 200, 50);  

        final JPasswordField campoPassword = new JPasswordField();   
        campoPassword.setBounds(100, 75, 100, 30);   

        JLabel etiquetaPassword = new JLabel("Contraseña:");    
        etiquetaPassword.setBounds(20, 75, 80, 30);    

        JButton botonValidar = new JButton("Validar");  
        botonValidar.setBounds(100, 120, 80, 30);    

        frame.add(campoPassword);  
        frame.add(etiquetaPassword);  
        frame.add(botonValidar);  
        frame.add(etiquetaResultado);  

        frame.setSize(300, 300);    
        frame.setLayout(null);    
        frame.setVisible(true);     

        botonValidar.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e) {       
                String contraseña = new String(campoPassword.getPassword());  

                // Validar si la contraseña es "12345"
                if (contraseña.equals("12345")) {
                    etiquetaResultado.setText("Contraseña correcta");  
                } else {
                    etiquetaResultado.setText("Contraseña incorrecta");  
                }
            }  
        });   
    }  
}