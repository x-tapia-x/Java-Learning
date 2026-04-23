package gestoresDeDisposición.FlowLayout;

import java.awt.*;    
import javax.swing.*;    

public class FlowLayout_ejer_02 {    
    JFrame frame;    

    FlowLayout_ejer_02() {    
        frame = new JFrame();    

        // Creando botones
        JButton b1 = new JButton("1");
        JButton b2 = new JButton("2");
        JButton b3 = new JButton("3");
        JButton b4 = new JButton("4");
        JButton b5 = new JButton("5");

        // Añadiendo los botones al frame
        frame.add(b1); frame.add(b2); frame.add(b3); frame.add(b4); frame.add(b5);

        // Configurando el layout con alineación a la derecha
        frame.setLayout(new FlowLayout(FlowLayout.RIGHT));

        // Configurando el frame
        frame.setSize(300, 300);    
        frame.setVisible(true);    
    }    

    public static void main(String[] args) {    
        new FlowLayout_ejer_02();    
    }    
}