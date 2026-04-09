package ejemplos.controles.jbutton;

import javax.swing.*;    

public class Ejem_04_JButton {    
    Ejem_04_JButton() {    
        JFrame frame = new JFrame("Ejemplo de JButton con Mnemónico");    
        JButton boton = new JButton("Guardar (Alt+S)");    
        boton.setBounds(100, 100, 150, 40);    
        boton.setMnemonic('S');  // Establece 'Alt+S' como mnemónico

        frame.add(boton);    
        frame.setSize(300, 200);    
        frame.setLayout(null);    
        frame.setVisible(true);    
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
    }    

    public static void main(String[] args) {    
        new Ejem_04_JButton();    
    }    
}
