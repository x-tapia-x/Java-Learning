package ejemplos;

import javax.swing.*;

public class Ejemplo_02_Herencia extends JFrame {
	public Ejemplo_02_Herencia() {
		// TODO Auto-generated constructor stub

		JButton boton = new JButton("Haz clic");
		boton.setBounds(130, 100, 100, 40);

		// Añadir el botón al marco
		add(boton);

		// Configuración del JFrame
		setSize(400, 500);
		setLayout(null);
		setVisible(true);
	}

	public static void main(String[] args) {
		new Ejemplo_02_Herencia();
	}
}
