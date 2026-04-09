package ejemplos.controles.jbutton;

import javax.swing.*;    

public class Ejem_03_JButton {    
    Ejem_03_JButton() {    
        JFrame frame = new JFrame("Ejemplo de JButton con Imagen");    
        JButton boton = new JButton(new ImageIcon("ruta/de/tu/imagen.png"));    
        boton.setBounds(100, 100, 100, 40);    

        frame.add(boton);    
        frame.setSize(300, 400);    
        frame.setLayout(null);    
        frame.setVisible(true);    
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Cerrar la aplicación al cerrar la ventana
    }    

    public static void main(String[] args) {    
        new Ejem_03_JButton();    
    }    
}
