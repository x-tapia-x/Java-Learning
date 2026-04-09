package ejemplos.controles.jpasswordfield;

import javax.swing.*;    

public class Ejem_01_JPasswordField {  
    public static void main(String[] args) {    
        JFrame frame = new JFrame("Ejemplo de JPasswordField");    
        JPasswordField campoPassword = new JPasswordField();   
        JLabel etiqueta = new JLabel("Contraseña:");    

        etiqueta.setBounds(20, 100, 80, 30);    
        campoPassword.setBounds(100, 100, 100, 30);    

        frame.add(campoPassword);  
        frame.add(etiqueta);  

        frame.setSize(300, 300);    
        frame.setLayout(null);    
        frame.setVisible(true);     
    }  
}