package ejemplos.controles.jslider;

import javax.swing.*;  
import javax.swing.event.*;  

public class Ejem_03_JSlider extends JFrame {  
    JLabel label;  

    public Ejem_03_JSlider() {  
        // Crear el deslizador
        JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 100, 50);  

        // Crear una etiqueta para mostrar el valor del deslizador
        label = new JLabel("Valor: 50");  
        label.setBounds(150, 200, 100, 30);  

        // Agregar un ChangeListener para monitorear los cambios en el valor del deslizador
        slider.addChangeListener(new ChangeListener() {  
            public void stateChanged(ChangeEvent e) {  
                int valor = ((JSlider) e.getSource()).getValue();  
                label.setText("Valor: " + valor);  
            }  
        });  

        // Configuración del deslizador
        slider.setBounds(100, 100, 300, 50);  
        slider.setMajorTickSpacing(20);  
        slider.setMinorTickSpacing(5);  
        slider.setPaintTicks(true);  
        slider.setPaintLabels(true);  

        // Agregar componentes al marco
        add(slider);  
        add(label);  

        // Configurar el marco
        setSize(500, 400);  
        setLayout(null);  
        setVisible(true);  
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  

    public static void main(String[] args) {  
        new Ejem_03_JSlider();  
    }  
}