package gestoresDeDisposición.GridBagLayout;

import java.awt.Button;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.*;

public class GridBagLayout_ejer01_DistribuirBotones extends JFrame {
	public static void main(String[] args) {
		GridBagLayout_ejer01_DistribuirBotones ejemplo = new GridBagLayout_ejer01_DistribuirBotones();
	}

	public GridBagLayout_ejer01_DistribuirBotones() {
		GridBagLayout grid = new GridBagLayout();
		GridBagConstraints gbc = new GridBagConstraints();
		setLayout(grid);
		setTitle("Ejemplo de GridBagLayout");

		// Configuramos el primer botón
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.gridx = 0;
		gbc.gridy = 0;
		this.add(new Button("Botón Uno"), gbc);

		// Configuramos el segundo botón
		gbc.gridx = 1;
		gbc.gridy = 0;
		this.add(new Button("Botón Dos"), gbc);

		// Tercer botón con mayor altura
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.ipady = 20;
		gbc.gridx = 0;
		gbc.gridy = 1;
		this.add(new Button("Botón Tres"), gbc);

		// Cuarto botón
		gbc.gridx = 1;
		gbc.gridy = 1;
		this.add(new Button("Botón Cuatro"), gbc);

		// Quinto botón que ocupa dos columnas
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.gridwidth = 2;
		this.add(new Button("Botón Cinco"), gbc);

		// Configuración final de la ventana
		setSize(300, 300);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}
}