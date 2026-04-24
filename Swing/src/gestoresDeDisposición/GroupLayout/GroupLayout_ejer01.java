package gestoresDeDisposición.GroupLayout;

import java.awt.*;
import javax.swing.*;

public class GroupLayout_ejer01 {
	public static void main(String[] args) {
		JFrame frame = new JFrame("Ejemplo GroupLayout");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container contentPanel = frame.getContentPane();
		GroupLayout layout = new GroupLayout(contentPanel);

		contentPanel.setLayout(layout);

		JLabel etiqueta = new JLabel("Click Aquí");
		JButton boton = new JButton("Presiona Este Botón");

		// Definir el grupo horizontal
		layout.setHorizontalGroup(
				layout.createSequentialGroup().addComponent(etiqueta).addGap(10, 20, 100).addComponent(boton));

		// Definir el grupo vertical
		layout.setVerticalGroup(
				layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(etiqueta).addComponent(boton));

		frame.pack();
		frame.setVisible(true);
	}
}
