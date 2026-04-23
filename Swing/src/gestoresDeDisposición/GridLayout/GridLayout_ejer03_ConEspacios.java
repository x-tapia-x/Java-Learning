package gestoresDeDisposición.GridLayout;

import java.awt.*;    
import javax.swing.*;    

public class GridLayout_ejer03_ConEspacios {    
    JFrame frame;    

    GridLayout_ejer03_ConEspacios() {    
        frame = new JFrame();    

        // Creación de botones
        JButton btn1 = new JButton("1");    
        JButton btn2 = new JButton("2");    
        JButton btn3 = new JButton("3");    
        JButton btn4 = new JButton("4");    
        JButton btn5 = new JButton("5");    
        JButton btn6 = new JButton("6");    
        JButton btn7 = new JButton("7");    
        JButton btn8 = new JButton("8");    
        JButton btn9 = new JButton("9");    

        // Añadir botones al frame
        frame.add(btn1); frame.add(btn2); frame.add(btn3);  
        frame.add(btn4); frame.add(btn5); frame.add(btn6);  
        frame.add(btn7); frame.add(btn8); frame.add(btn9);    

        // Estableciendo GridLayout con 3 filas, 3 columnas, gap horizontal de 20 y vertical de 25
        frame.setLayout(new GridLayout(3, 3, 20, 25));    

        // Configuración del frame
        frame.setSize(300, 300);    
        frame.setVisible(true);    
    }    

    public static void main(String[] args) {    
        new GridLayout_ejer03_ConEspacios();    
    }    
}