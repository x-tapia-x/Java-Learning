package ejemplos.basicos.jlayeredpane;

import javax.swing.*;
import java.awt.*;

public class Ejem_01_JLayeredPane extends JFrame {
	public Ejem_01_JLayeredPane() {
		super("Ejemplo de JLayeredPane");
		setSize(300, 300);

		// Crear un JLayeredPane
		JLayeredPane pane = getLayeredPane();

		// Crear botones con diferentes colores
		JButton botonSuperior = new JButton();
		botonSuperior.setBackground(Color.white);
		botonSuperior.setBounds(20, 20, 100, 100);

		JButton botonMedio = new JButton();
		botonMedio.setBackground(Color.red);
		botonMedio.setBounds(50, 50, 100, 100);

		JButton botonInferior = new JButton();
		botonInferior.setBackground(Color.cyan);
		botonInferior.setBounds(80, 80, 100, 100);

		// Agregar los botones al pane en diferentes capas
		pane.add(botonInferior, new Integer(1)); // Capa inferior
		pane.add(botonMedio, new Integer(2)); // Capa media
		pane.add(botonSuperior, new Integer(3)); // Capa superior
	}

	public static void main(String[] args) {
		Ejem_01_JLayeredPane panel = new Ejem_01_JLayeredPane();
		panel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		panel.setVisible(true);
	}
}