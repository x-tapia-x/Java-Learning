package ejemplos.controles.jpasswordfield;

import javax.swing.*;    
import java.awt.event.*;  

public class Ejem_02_JPasswordField {  
    public static void main(String[] args) {    
        JFrame frame = new JFrame("Ejemplo de JPasswordField con ActionListener");    
        final JLabel etiquetaResultado = new JLabel();            
        etiquetaResultado.setBounds(20, 150, 250, 50);  

        final JPasswordField campoPassword = new JPasswordField();   
        campoPassword.setBounds(100, 75, 100, 30);   

        JLabel etiquetaUsuario = new JLabel("Usuario:");    
        etiquetaUsuario.setBounds(20, 20, 80, 30);    

        JLabel etiquetaPassword = new JLabel("Contraseña:");    
        etiquetaPassword.setBounds(20, 75, 80, 30);    

        JButton botonLogin = new JButton("Login");  
        botonLogin.setBounds(100, 120, 80, 30);    

        final JTextField campoUsuario = new JTextField();  
        campoUsuario.setBounds(100, 20, 100, 30);    

        frame.add(campoPassword);  
        frame.add(etiquetaUsuario);  
        frame.add(etiquetaPassword);  
        frame.add(botonLogin);  
        frame.add(campoUsuario);  
        frame.add(etiquetaResultado);  

        frame.setSize(300, 300);    
        frame.setLayout(null);    
        frame.setVisible(true);     

        botonLogin.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e) {       
                String usuario = campoUsuario.getText();  
                String contraseña = new String(campoPassword.getPassword());  
                etiquetaResultado.setText("Usuario: " + usuario + ", Contraseña: " + contraseña);          
            }  
        });   
    }  
}
