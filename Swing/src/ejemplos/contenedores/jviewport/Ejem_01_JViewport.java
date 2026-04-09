package ejemplos.contenedores.jviewport;

import java.awt.BorderLayout;  
import java.awt.Color;  
import java.awt.Dimension;  
import javax.swing.JButton;  
import javax.swing.JFrame;  
import javax.swing.JLabel;  
import javax.swing.JScrollPane;  
import javax.swing.border.LineBorder;  

public class Ejem_01_JViewport {  
    public static void main(String[] args) {  
        // Crear el marco principal
        JFrame frame = new JFrame("Ejemplo de JViewport");  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  

        // Crear un JLabel grande para hacer scroll
        JLabel label = new JLabel("Contenido Grande para Desplazarse");  
        label.setPreferredSize(new Dimension(1000, 1000));  // Establecer un tamaño grande
        JScrollPane scrollPane = new JScrollPane(label);  // Añadir el JLabel al JScrollPane

        // Crear un botón y añadirlo al viewport del JScrollPane
        JButton boton = new JButton("Botón dentro del Viewport");  
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);  
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);  
        scrollPane.setViewportBorder(new LineBorder(Color.RED));  // Bordes alrededor del viewport
        scrollPane.getViewport().add(boton, null);  // Añadir el botón directamente al viewport

        // Añadir el JScrollPane al frame
        frame.add(scrollPane, BorderLayout.CENTER);  
        frame.setSize(400, 300);  
        frame.setVisible(true);  
    }  
}