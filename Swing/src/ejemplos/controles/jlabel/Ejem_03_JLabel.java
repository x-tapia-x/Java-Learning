package ejemplos.controles.jlabel;

import javax.swing.*;  

public class Ejem_03_JLabel {  
    public static void main(String[] args) {  
        JFrame frame = new JFrame("Ejemplo de JLabel con Imagen");  
        Icon icono = new ImageIcon("ruta/de/tu/imagen.png");  // Cargar una imagen
        JLabel etiquetaConImagen = new JLabel(icono);  
        etiquetaConImagen.setBounds(50, 50, 200, 200);  

        frame.add(etiquetaConImagen);  

        frame.setSize(300, 300);  
        frame.setLayout(null);  
        frame.setVisible(true);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}