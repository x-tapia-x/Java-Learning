package ejemplos.menus.jtoolbar;

import java.awt.BorderLayout;  
import java.awt.Container;  
import javax.swing.JButton;  
import javax.swing.JComboBox;  
import javax.swing.JFrame;  
import javax.swing.JScrollPane;  
import javax.swing.JTextArea;  
import javax.swing.JToolBar;  

public class Ejem_01_JToolBar {  
    public static void main(final String args[]) {  
        // Crear el marco principal
        JFrame frame = new JFrame("Ejemplo de JToolBar");  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  

        // Crear la barra de herramientas
        JToolBar toolbar = new JToolBar();  
        toolbar.setRollover(true);  // Habilitar el efecto rollover

        // Añadir botones a la barra de herramientas
        JButton botonArchivo = new JButton("Archivo");  
        toolbar.add(botonArchivo);  
        toolbar.addSeparator();  // Añadir un separador
        toolbar.add(new JButton("Editar"));  

        // Añadir una lista desplegable
        toolbar.add(new JComboBox<>(new String[] { "Opción 1", "Opción 2", "Opción 3" }));  

        // Añadir la barra de herramientas al contenido del marco
        Container contentPane = frame.getContentPane();  
        contentPane.add(toolbar, BorderLayout.NORTH);  

        // Crear un área de texto con scroll
        JTextArea textArea = new JTextArea();  
        JScrollPane scrollPane = new JScrollPane(textArea);  
        contentPane.add(scrollPane, BorderLayout.CENTER);  

        // Configurar el marco
        frame.setSize(450, 300);  
        frame.setVisible(true);  
    }  
}
