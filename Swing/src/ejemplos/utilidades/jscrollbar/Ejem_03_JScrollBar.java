package ejemplos.utilidades.jscrollbar;

import javax.swing.*;  
import java.awt.event.*;  
import java.awt.*;

public class Ejem_03_JScrollBar {  
    JFrame frame;  
    JPanel panel;  

    Ejem_03_JScrollBar() {  
        frame = new JFrame("Scrollbar Horizontal");  

        // Crear un panel cuyo color cambiará
        panel = new JPanel();  
        panel.setBounds(50, 50, 300, 100);  
        frame.add(panel);  

        // Crear una barra de desplazamiento horizontal
        JScrollBar barraHorizontal = new JScrollBar(JScrollBar.HORIZONTAL, 128, 20, 0, 255);  
        barraHorizontal.setBounds(50, 200, 300, 20);  
        frame.add(barraHorizontal);  

        // Listener para cambiar el color de fondo basado en el valor de la barra
        barraHorizontal.addAdjustmentListener(new AdjustmentListener() {  
            public void adjustmentValueChanged(AdjustmentEvent e) {  
                int valor = barraHorizontal.getValue();  
                panel.setBackground(new Color(valor, valor, valor));  
            }  
        });  

        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_03_JScrollBar();  
    }  
}
