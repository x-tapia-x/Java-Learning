package ejemplos.utilidades.jscrollbar;

import javax.swing.*;

import java.awt.Color;
import java.awt.event.*;

public class Ejem_04_JScrollBar {  
    JFrame frame;  
    JPanel panel;  

    Ejem_04_JScrollBar() {  
        frame = new JFrame("Scrollbar Dinámico");  

        // Crear un panel cuyo tamaño será ajustado dinámicamente
        panel = new JPanel();  
        panel.setBounds(50, 50, 100, 100);  
        panel.setBackground(Color.BLUE);  
        frame.add(panel);  

        // Barra de desplazamiento vertical para ajustar la altura
        JScrollBar barraAltura = new JScrollBar(JScrollBar.VERTICAL, 100, 20, 50, 200);  
        barraAltura.setBounds(300, 50, 20, 200);  
        frame.add(barraAltura);  

        // Barra de desplazamiento horizontal para ajustar el ancho
        JScrollBar barraAncho = new JScrollBar(JScrollBar.HORIZONTAL, 100, 20, 50, 300);  
        barraAncho.setBounds(50, 300, 200, 20);  
        frame.add(barraAncho);  

        // Listeners para ajustar las dimensiones del panel
        barraAltura.addAdjustmentListener(new AdjustmentListener() {  
            public void adjustmentValueChanged(AdjustmentEvent e) {  
                panel.setSize(panel.getWidth(), barraAltura.getValue());  
            }  
        });  

        barraAncho.addAdjustmentListener(new AdjustmentListener() {  
            public void adjustmentValueChanged(AdjustmentEvent e) {  
                panel.setSize(barraAncho.getValue(), panel.getHeight());  
            }  
        });  

        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_04_JScrollBar();  
    }  
}
