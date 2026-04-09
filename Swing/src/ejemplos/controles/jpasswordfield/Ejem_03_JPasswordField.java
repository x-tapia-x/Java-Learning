package ejemplos.controles.jpasswordfield;

import javax.swing.*;    

public class Ejem_03_JPasswordField {  
    public static void main(String[] args) {    
        JFrame frame = new JFrame("Cambiar Carácter de Eco en JPasswordField");    
        JPasswordField campoPassword = new JPasswordField();   
        campoPassword.setBounds(100, 100, 100, 30);    

        // Cambiar el carácter que oculta la contraseña
        campoPassword.setEchoChar('#');  

        JLabel etiqueta = new JLabel("Contraseña:");    
        etiqueta.setBounds(20, 100, 80, 30);    

        frame.add(campoPassword);  
        frame.add(etiqueta);  

        frame.setSize(300, 300);    
        frame.setLayout(null);    
        frame.setVisible(true);     
    }  
}