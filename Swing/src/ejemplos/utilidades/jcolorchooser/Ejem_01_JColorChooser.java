package ejemplos.utilidades.jcolorchooser;

import java.awt.event.*;    
import java.awt.*;    
import javax.swing.*;     

public class Ejem_01_JColorChooser extends JFrame implements ActionListener {    
    JButton botonColor;    
    Container contenedor;    

    Ejem_01_JColorChooser() {    
        contenedor = getContentPane();    
        contenedor.setLayout(new FlowLayout());         

        // Crear botón para seleccionar color
        botonColor = new JButton("Seleccionar Color");    
        botonColor.addActionListener(this);         

        contenedor.add(botonColor);    
    }    

    public void actionPerformed(ActionEvent e) {    
        // Color inicial (rojo)
        Color colorInicial = Color.RED;    

        // Mostrar el cuadro de diálogo del selector de color
        Color colorSeleccionado = JColorChooser.showDialog(this, "Seleccione un color", colorInicial);    

        // Cambiar el fondo al color seleccionado
        if (colorSeleccionado != null) {
            contenedor.setBackground(colorSeleccionado);    
        }
    }    

    public static void main(String[] args) {    
        Ejem_01_JColorChooser ventana = new Ejem_01_JColorChooser();    
        ventana.setSize(400,400);    
        ventana.setVisible(true);    
        ventana.setDefaultCloseOperation(EXIT_ON_CLOSE);    
    }    
}