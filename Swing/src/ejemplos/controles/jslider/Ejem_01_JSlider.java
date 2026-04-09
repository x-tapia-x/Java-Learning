package ejemplos.controles.jslider;

import javax.swing.*;  

public class Ejem_01_JSlider extends JFrame {  
    public Ejem_01_JSlider() {  
        // Crear el deslizador con un valor inicial de 25, y un rango de 0 a 50
        JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 50, 25);  

        // Crear un panel y agregar el deslizador
        JPanel panel = new JPanel();  
        panel.add(slider);  

        // Agregar el panel al marco
        add(panel);  
    }  

    public static void main(String s[]) {  
        Ejem_01_JSlider frame = new Ejem_01_JSlider();  
        frame.pack();  
        frame.setVisible(true);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}
