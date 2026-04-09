package ejemplos.utilidades.jscrollbar;

import javax.swing.*;  
import java.awt.event.*;  

public class Ejem_02_JScrollBar {  
    JFrame frame;  
    JLabel etiqueta;  

    Ejem_02_JScrollBar() {  
        frame = new JFrame("Scrollbar con Listener");  

        // Crear una etiqueta para mostrar el valor
        etiqueta = new JLabel();  
        etiqueta.setHorizontalAlignment(JLabel.CENTER);    
        etiqueta.setSize(200, 50);  
        frame.add(etiqueta);  

        // Crear una barra de desplazamiento
        JScrollBar barra = new JScrollBar(JScrollBar.VERTICAL, 0, 20, 0, 100);  
        barra.setBounds(100, 100, 50, 100);  
        frame.add(barra);  

        // Agregar un AdjustmentListener para capturar cambios en la barra
        barra.addAdjustmentListener(new AdjustmentListener() {  
            public void adjustmentValueChanged(AdjustmentEvent e) {  
                etiqueta.setText("Valor actual: " + barra.getValue());  
            }  
        });  

        frame.setSize(300, 300);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_02_JScrollBar();  
    }  
}