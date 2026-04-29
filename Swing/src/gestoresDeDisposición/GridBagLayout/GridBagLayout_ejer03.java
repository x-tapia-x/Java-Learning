package gestoresDeDisposición.GridBagLayout;

import javax.swing.*;
import java.awt.*;

public class GridBagLayout_ejer03 {

	public static void main(String[] args) {

		JFrame frame = new JFrame("Formulario fijo");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		Container pane = frame.getContentPane();
		pane.setLayout(new GridBagLayout());

		GridBagConstraints c = new GridBagConstraints();

		c.insets = new Insets(5, 5, 5, 5); // margen entre componentes

		// 🔹 CIUDAD
		JLabel lblCiudad = new JLabel("Ciudad: ");
		configurarLabel(lblCiudad, 100, 25, SwingConstants.LEFT);
		JComboBox<String> cbCiudad = new JComboBox<>(new String[] { "Madrid", "Bilbao", "Santander" });
		cbCiudad.setPreferredSize(new Dimension(120, 25));

		c.gridx = 0;
		c.gridy = 0;
		c.weightx = 0;
		c.fill = GridBagConstraints.NONE;
		pane.add(lblCiudad, c);

		c.gridx = 1;
		pane.add(cbCiudad, c);

		// 🔹 NÚMERO ENTRADAS
		JLabel lblEntradas = new JLabel("Entradas:");
		configurarLabel(lblEntradas, 100, 25, SwingConstants.LEFT);
		JTextField tfEntradas = new JTextField();
		tfEntradas.setPreferredSize(new Dimension(60, 25));

		c.gridx = 0;
		c.gridy = 1;
		pane.add(lblEntradas, c);

		c.gridx = 1;
		pane.add(tfEntradas, c);

		// 🔹 TIPO ENTRADA (3 radios en la misma fila)
		JLabel lblTipo = new JLabel("Tipo:");
		configurarLabel(lblTipo, 100, 25, SwingConstants.LEFT);

		JRadioButton rb1 = new JRadioButton("Pista");
		JRadioButton rb2 = new JRadioButton("Grada");
		JRadioButton rb3 = new JRadioButton("Palco");

		ButtonGroup group = new ButtonGroup();
		group.add(rb1);
		group.add(rb2);
		group.add(rb3);

		c.gridx = 0;
		c.gridy = 2;
		pane.add(lblTipo, c);

		c.gridx = 0;
		c.gridy = 3;
		pane.add(rb1, c);

		c.gridx = 1;
		pane.add(rb2, c);

		c.gridx = 2;
		pane.add(rb3, c);

		// 🔹 CÓDIGO DESCUENTO
		JLabel lblCod = new JLabel("Código:");
		configurarLabel(lblCod, 100, 25, SwingConstants.LEFT);
		JTextField tfCod = new JTextField();
		tfCod.setPreferredSize(new Dimension(100, 25));

		c.gridx = 0;
		c.gridy = 4;
		pane.add(lblCod, c);

		c.gridx = 1;
		pane.add(tfCod, c);

		// 🔹 CHECKBOX
		JCheckBox cbPulsera = new JCheckBox("Pulsera");

		c.gridx = 0;
		c.gridy = 5;
		pane.add(cbPulsera, c);

		// 🔹 BOTÓN
		JButton btn = new JButton("Enviar");
		btn.setPreferredSize(new Dimension(120, 30));

		c.gridx = 0;
		c.gridy = 6;
		pane.add(btn, c);

		frame.pack(); // ajusta tamaño perfecto
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}

	private static void configurarLabel(JLabel label, int ancho, int alto, int alineacion) {
		label.setPreferredSize(new Dimension(ancho, alto));
		label.setHorizontalAlignment(alineacion);
	}
}