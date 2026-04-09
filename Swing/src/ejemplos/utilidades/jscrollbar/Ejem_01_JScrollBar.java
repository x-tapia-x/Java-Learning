package ejemplos.utilidades.jscrollbar;

import javax.swing.*;

public class Ejem_01_JScrollBar {  
    JFrame frame;  

    Ejem_01_JScrollBar() {  
        frame = new JFrame("Ejemplo de ScrollBar");  

        // Crear una barra de desplazamiento vertical
        JScrollBar barra = new JScrollBar();  
        barra.setBounds(100, 100, 50, 100);  

        // Agregar la barra al JFrame
        frame.add(barra);  
        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_01_JScrollBar();  
    }  
}