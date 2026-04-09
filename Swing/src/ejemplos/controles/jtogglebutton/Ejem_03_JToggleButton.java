package ejemplos.controles.jtogglebutton;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Ejem_03_JToggleButton extends JFrame {
    public static void main(String[] args) {
        new Ejem_03_JToggleButton();
    }

    private JToggleButton boton;

    Ejem_03_JToggleButton() {
        setTitle("Ejemplo de JToggleButton con Iconos");
        setLayout(new FlowLayout());

        // Cargar los íconos
        Icon iconEncendido = new ImageIcon("ruta/al/iconoEncendido.png");
        Icon iconApagado = new ImageIcon("ruta/al/iconoApagado.png");

        // Inicializar el JToggleButton con ícono
        boton = new JToggleButton(iconEncendido);
        boton.setSelectedIcon(iconApagado);

        add(boton);
        setSize(300, 200);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}