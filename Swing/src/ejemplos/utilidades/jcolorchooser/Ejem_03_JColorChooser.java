package ejemplos.utilidades.jcolorchooser;

import javax.swing.*;  
import java.awt.*;  
import java.awt.event.*;  

public class Ejem_03_JColorChooser extends JFrame implements ActionListener {  
    JButton botonColorFondo, botonColorTexto;  
    JTextArea areaTexto;  

    Ejem_03_JColorChooser() {  
        setTitle("Selector de Color Avanzado");  

        // Crear botones
        botonColorFondo = new JButton("Cambiar Color de Fondo");  
        botonColorFondo.setBounds(50, 250, 200, 30);  
        botonColorTexto = new JButton("Cambiar Color de Texto");  
        botonColorTexto.setBounds(300, 250, 200, 30);  

        // Crear JTextArea
        areaTexto = new JTextArea("Escriba aquí...");  
        areaTexto.setBounds(50, 50, 400, 150);  

        // Añadir ActionListeners a los botones
        botonColorFondo.addActionListener(this);  
        botonColorTexto.addActionListener(this);  

        // Añadir componentes al frame
        add(botonColorFondo);  
        add(botonColorTexto);  
        add(areaTexto);  

        setLayout(null);  
        setSize(600, 400);  
        setVisible(true);  
    }  

    public void actionPerformed(ActionEvent e) {  
        if (e.getSource() == botonColorFondo) {
            // Cambiar el color de fondo
            Color colorFondo = JColorChooser.showDialog(this, "Seleccione el color de fondo", Color.WHITE);  
            if (colorFondo != null) {
                areaTexto.setBackground(colorFondo);  
            }
        } else if (e.getSource() == botonColorTexto) {
            // Cambiar el color del texto
            Color colorTexto = JColorChooser.showDialog(this, "Seleccione el color del texto", Color.BLACK);  
            if (colorTexto != null) {
                areaTexto.setForeground(colorTexto);  
            }
        }
    }  

    public static void main(String[] args) {  
        new Ejem_03_JColorChooser();  
    }  
}
