package ejemplos.controles.jtextarea;

import javax.swing.*;  

public class Ejem_03_JTextArea {  
    public static void main(String[] args) {  
        JFrame frame = new JFrame("Insertar y Agregar Texto en JTextArea");  
        JTextArea areaTexto = new JTextArea();  
        areaTexto.setBounds(50, 50, 300, 200);  

        // Insertar texto en la posición 0 (al inicio)
        areaTexto.insert("Texto inicial\n", 0);  

        // Agregar texto al final del área de texto
        areaTexto.append("Este texto se agrega al final.");  

        frame.add(areaTexto);  
        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  
}