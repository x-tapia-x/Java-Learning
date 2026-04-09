package ejemplos.controles.jbutton;

import javax.swing.*;    

public class Ejem_05_JButton {    
    Ejem_05_JButton() {    
        JFrame frame = new JFrame("Ejemplo de JButton Deshabilitado");    
        JButton boton = new JButton("No disponible");    
        boton.setBounds(100, 100, 150, 40);    
        boton.setEnabled(false);  // Deshabilitar el botón

        frame.add(boton);    
        frame.setSize(300, 200);    
        frame.setLayout(null);    
        frame.setVisible(true);    
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
    }    

    public static void main(String[] args) {    
        new Ejem_05_JButton();    
    }    
}