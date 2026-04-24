package gestoresDeDisposición.GroupLayout;

import java.awt.Container;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import static javax.swing.GroupLayout.Alignment.*;

public class GroupLayout_ejer02_MultiplesComponentes {
	public static void main(String[] args) {
		JFrame frame = new JFrame("Ejemplo GroupLayout 2");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container panel = frame.getContentPane();
		GroupLayout layout = new GroupLayout(panel);

		layout.setAutoCreateGaps(true);
		layout.setAutoCreateContainerGaps(true);
		panel.setLayout(layout);

		JButton boton1 = new JButton("Botón 1");
		JButton boton2 = new JButton("Botón 2");
		JButton boton3 = new JButton("Botón 3");

		// Definir el grupo horizontal
		layout.setHorizontalGroup(layout.createSequentialGroup()
				.addGroup(layout.createParallelGroup(LEADING).addComponent(boton1).addComponent(boton3))
				.addGroup(layout.createParallelGroup(TRAILING).addComponent(boton2)));

		// Definir el grupo vertical
		layout.setVerticalGroup(layout.createSequentialGroup()
				.addGroup(layout.createParallelGroup(BASELINE).addComponent(boton1).addComponent(boton2))
				.addGroup(layout.createParallelGroup(BASELINE).addComponent(boton3)));

		frame.pack();
		frame.setVisible(true);
	}
}