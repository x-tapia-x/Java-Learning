package concierto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// NO CORREGIR ESTE, solo es una prueba

public class ConciertoResponsive implements ActionListener {

	JLabel ciudad, numEntradas, tipoEntradas, codDescuento;
	JTextField tfNumEntradas, tfCodDescuento;
	JButton botonEnviar;
	JComboBox<String> cbCiudad;
	JRadioButton rbTipoPista, rbTipoGrada, rbTipoPalco;
	ButtonGroup grupoTipo;
	JCheckBox cbPulcera;
	JFrame frame;

	String[] ciudades = { "Seleccionar", "Madrid", "Santander", "Bilbao" };

	public ConciertoResponsive() {

		frame = new JFrame("Entradas Concierto");

		Image icono = Toolkit.getDefaultToolkit().getImage(
				getClass().getResource("concierto.png"));
		frame.setIconImage(icono);

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new GridBagLayout());

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1;

		/*** CIUDAD ***/
		ciudad = new JLabel("Ciudad:");
		cbCiudad = new JComboBox<>(ciudades);

		gbc.gridx = 0;
		gbc.gridy = 0;
		frame.add(ciudad, gbc);
		gbc.gridx = 1;
		frame.add(cbCiudad, gbc);
		
		/*** NUMERO ENTRADAS ***/
		numEntradas = new JLabel("Número entradas:");
		tfNumEntradas = new JTextField(5);

		gbc.gridx = 2;
		frame.add(numEntradas, gbc);
		gbc.gridx = 3;
		frame.add(tfNumEntradas, gbc);

		/*** TIPO ENTRADAS ***/
		tipoEntradas = new JLabel("Tipo entrada:");

		rbTipoPista = new JRadioButton("Pista");
		rbTipoGrada = new JRadioButton("Grada");
		rbTipoPalco = new JRadioButton("Palco");

		grupoTipo = new ButtonGroup();
		grupoTipo.add(rbTipoPista);
		grupoTipo.add(rbTipoGrada);
		grupoTipo.add(rbTipoPalco);

		gbc.gridy = 1;
		gbc.gridx = 0;
		frame.add(tipoEntradas, gbc);

		gbc.gridx = 1;
		frame.add(rbTipoPista, gbc);

		gbc.gridx = 2;
		frame.add(rbTipoGrada, gbc);

		gbc.gridx = 3;
		frame.add(rbTipoPalco, gbc);

		/*** CODIGO DESCUENTO ***/
		codDescuento = new JLabel("Código descuento:");
		tfCodDescuento = new JTextField(10);

		gbc.gridy = 2;
		gbc.gridx = 0;
		frame.add(codDescuento, gbc);

		gbc.gridx = 1;
		frame.add(tfCodDescuento, gbc);

		/*** PULCERA ***/
		cbPulcera = new JCheckBox("Pulsera");

		gbc.gridx = 2;
		frame.add(cbPulcera, gbc);

		/*** BOTON ENVIAR ***/
		botonEnviar = new JButton("Enviar"); // ocupa 4 columnas
		botonEnviar.addActionListener(this);

		gbc.gridy = 3;
		gbc.gridx = 0;
		gbc.gridwidth = 4;
		gbc.fill = GridBagConstraints.HORIZONTAL;

		frame.add(botonEnviar, gbc);

		frame.pack(); // 
		frame.setMinimumSize(new Dimension(500, 300));
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		int entradas;

		try {
			entradas = Integer.parseInt(tfNumEntradas.getText());
			if (entradas < 1 || entradas > 10) {
				mensajeValidar("Número de entradas inválido");
				return;
			}
		} catch (NumberFormatException ex) {
			mensajeValidar("Entradas deben ser numéricas");
			return;
		}

		String cod = tfCodDescuento.getText();
		if (!cod.isEmpty() && !cod.matches("[a-zA-Z]{3,4}[0-9]{1,3}")) {
			mensajeValidar("Código descuento incorrecto");
			return;
		}

		String ciudadSel = (String) cbCiudad.getSelectedItem();
		if (ciudadSel.equals("Seleccionar")) {
			mensajeValidar("Selecciona una ciudad");
			return;
		}

		double precio = switch (ciudadSel) {
			case "Madrid" -> 30;
			case "Santander" -> 32;
			case "Bilbao" -> 28;
			default -> 0;
		};

		if (rbTipoGrada.isSelected()) precio += precio * 0.20;
		else if (rbTipoPalco.isSelected()) precio += precio * 0.35;
		else if (!rbTipoPista.isSelected()) {
			mensajeValidar("Selecciona tipo de entrada");
			return;
		}

		if (cbPulcera.isSelected()) precio += 5;

		double total = precio * entradas;

		JOptionPane.showMessageDialog(frame,
				"Precio por entrada: " + precio +
				"\nTotal: " + total);
	}

	public void mensajeValidar(String msg) {
		JOptionPane.showMessageDialog(frame, msg, "Aviso",
				JOptionPane.WARNING_MESSAGE);
	}

	public static void main(String[] args) {
		new ConciertoResponsive();
	}
}