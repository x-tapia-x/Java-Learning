package ejemplos.controles.jslider;

import javax.swing.*;  

public class Ejem_04_JSlider extends JFrame {  
    public Ejem_04_JSlider() {  
        // Crear un deslizador vertical con un rango de 0 a 100 y valor inicial de 50
        JSlider slider = new JSlider(JSlider.VERTICAL, 0, 100, 50);  

        // Configurar las marcas y etiquetas
        slider.setMajorTickSpacing(20);  
        slider.setMinorTickSpacing(5);  
        slider.setPaintTicks(true);  
        slider.setPaintLabels(true);  

        // Agregar el deslizador al marco
        add(slider);  

        // Configurar el marco
        setSize(100, 400);  
        setLayout(null);  
        setVisible(true);  
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  

    public static void main(String[] args) {  
        new Ejem_04_JSlider();  
    }  
}