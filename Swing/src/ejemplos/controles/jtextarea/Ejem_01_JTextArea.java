package ejemplos.controles.jtextarea;

import javax.swing.*;  

public class Ejem_01_JTextArea {  
    Ejem_01_JTextArea() {  
        JFrame frame = new JFrame("Ejemplo de JTextArea");  
        JTextArea areaTexto = new JTextArea("Bienvenido a Java Swing");  
        areaTexto.setBounds(10, 30, 200, 200);  

        frame.add(areaTexto);  
        frame.setSize(300, 300);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_01_JTextArea();  
    }  
}
