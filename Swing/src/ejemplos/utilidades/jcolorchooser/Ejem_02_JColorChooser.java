package ejemplos.utilidades.jcolorchooser;

import javax.swing.*;  
import java.awt.*;  
import java.awt.event.*;  

public class Ejem_02_JColorChooser extends JFrame implements ActionListener {  
    JButton botonSeleccionColor;  
    JTextArea areaTexto;  

    Ejem_02_JColorChooser() {  
        // Configurar el JFrame
        setTitle("Ejemplo de JColorChooser con JTextArea");  

        // Crear el botón para seleccionar color
        botonSeleccionColor = new JButton("Cambiar Color de Fondo");  
        botonSeleccionColor.setBounds(200, 250, 200, 30);  

        // Crear el área de texto
        areaTexto = new JTextArea();  
        areaTexto.setBounds(10, 10, 300, 200);  

        // Añadir ActionListener al botón
        botonSeleccionColor.addActionListener(this);  

        // Añadir componentes al frame
        add(botonSeleccionColor);  
        add(areaTexto);  

        setLayout(null);  
        setSize(500, 400);  
        setVisible(true);  
    }  

    public void actionPerformed(ActionEvent e) {  
        // Mostrar el cuadro de diálogo del selector de color
        Color colorSeleccionado = JColorChooser.showDialog(this, "Elija un color", Color.CYAN);  

        // Cambiar el fondo del JTextArea al color seleccionado
        if (colorSeleccionado != null) {
            areaTexto.setBackground(colorSeleccionado);  
        }
    }  

    public static void main(String[] args) {  
        new Ejem_02_JColorChooser();  
    }  
}