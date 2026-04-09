package ejemplos.controles.jtextarea;

import javax.swing.*;  

public class Ejem_05_JTextArea {  
    public static void main(String[] args) {  
        JFrame frame = new JFrame("JTextArea con Filas y Columnas");  
        JTextArea areaTexto = new JTextArea(5, 20);  // 5 filas y 20 columnas

        JScrollPane scrollPane = new JScrollPane(areaTexto);  // Añadir barra de desplazamiento
        scrollPane.setBounds(50, 50, 300, 150);  

        frame.add(scrollPane);  
        frame.setSize(400, 300);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  
}
