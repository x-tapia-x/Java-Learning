package concierto;

import javax.swing.*;

import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.*;

public class Concierto extends JFrame implements ActionListener {

	JLabel ciudad, numEntradas, tipoEntradas, codDescuento;
	JTextField tfNumEntradas, tfCodDescuento;
	JButton botonEnviar;
	JComboBox<String> cbCiudad;
	JRadioButton rbTipoPista;
	JRadioButton rbTipoGrada;
	JRadioButton rbTipoPalco;
	ButtonGroup grupoTipo;
	JCheckBox cbPulcera;
	JFrame frame;

	String[] ciudades = { "Seleccionar", "Madrid", "Santander", "Bilbao" };

	Concierto() {

		// setTitle("Entradas Concierto");
		frame = new JFrame("Entradas Concierto");
		Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("concierto.png"));

		frame.setIconImage(icono);

		frame.setLayout(new GridBagLayout());

		GridBagConstraints gbc = new GridBagConstraints();

		gbc.insets = new Insets(5, 5, 5, 5);

		int tamAncho = 175;
		int tamLargo = 25;

		/*** CIUDAD ***/
		ciudad = new JLabel("Ciudad: ");

		configurarLabel(ciudad, tamAncho, tamLargo, SwingConstants.LEFT);

		gbc.gridx = 0;
		gbc.gridy = 0;

		frame.add(ciudad, gbc);

		cbCiudad = new JComboBox<>(ciudades);

		gbc.gridx = 1;

		frame.add(cbCiudad, gbc);

		/*** NUMERO ENTRADAS ***/
		numEntradas = new JLabel("Número de entradas: ");

		gbc.gridx = 2;

		configurarLabel(numEntradas, tamAncho, tamLargo, SwingConstants.LEFT);

		frame.add(numEntradas, gbc);

		tfNumEntradas = new JTextField(2);
		tfNumEntradas.setHorizontalAlignment(SwingConstants.RIGHT);

		gbc.gridx = 3;

		frame.add(tfNumEntradas, gbc);

		/*** TIPO ENTRADAS ***/
		tipoEntradas = new JLabel("Tipo de entrada: ");

		gbc.gridy = 1;
		gbc.gridx = 0;

		frame.add(tipoEntradas, gbc);

		configurarLabel(tipoEntradas, tamAncho, tamLargo, SwingConstants.LEFT);

		rbTipoPista = new JRadioButton("Pista");
		rbTipoGrada = new JRadioButton("Grada");
		rbTipoPalco = new JRadioButton("Palco");

		grupoTipo = new ButtonGroup();

		grupoTipo.add(rbTipoPista);
		grupoTipo.add(rbTipoGrada);
		grupoTipo.add(rbTipoPalco);

		gbc.gridx = 1;
		frame.add(rbTipoPista, gbc);

		gbc.gridx = 2;
		frame.add(rbTipoGrada, gbc);

		gbc.gridx = 3;
		frame.add(rbTipoPalco, gbc);

		/*** CODIGO DESCUENTO ***/
		codDescuento = new JLabel("Código de descuento: ");

		tfCodDescuento = new JTextField(10);

		configurarLabel(codDescuento, tamAncho, tamLargo, SwingConstants.LEFT);

		gbc.gridy = 2;
		gbc.gridx = 0;

		frame.add(codDescuento, gbc);

		gbc.gridx = 1;

		frame.add(tfCodDescuento, gbc);

		/*** PULCERA ***/
		gbc.gridx = 2;
		cbPulcera = new JCheckBox("Pulcera");
		frame.add(cbPulcera, gbc);

		/*** BOTON ENVIAR ***/
		gbc.gridwidth = 4; // ocupa 4 columnas

		botonEnviar = new JButton("Enviar");

		botonEnviar.addActionListener(this);

		// boton
		gbc.gridy = 3;
		gbc.gridx = 0;

		botonEnviar.setPreferredSize(new Dimension(600, 25));

		frame.add(botonEnviar, gbc);

		gbc.gridwidth = 1; // restaurar

		frame.setSize(650, 450);

		frame.setVisible(true);

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

	public void actionPerformed(ActionEvent e) {
		int entradas;
		try {
			entradas = Integer.parseInt(tfNumEntradas.getText());
			if (entradas < 1 || entradas > 10) {
				mensajeValidar("Error en el número de entradas");
				return;
			}

		} catch (NumberFormatException ex) {
			mensajeValidar("Las entradas tienen que ser numericas");
			return;
		}
		String codDescuento = tfCodDescuento.getText();
		if (!codDescuento.equals("")) {
			if (!codDescuento.matches("[a-zA-Z]{3,4}[0-9]{1,3}")) {
				mensajeValidar("Formato de código de descuento Incorrecto");
				return;
			} else {
			}
		}
		String ciudad = ciudades[cbCiudad.getSelectedIndex()];
		double precioEntrada = 0;
		double precioTotal = 0;
		if (ciudad.equals("Seleccionar")) {
			mensajeValidar("Selecciona una ciudad");
			return;
		} else if (ciudad.equals("Madrid")) {
			precioEntrada += 30;
		} else if (ciudad.equals("Santander")) {
			precioEntrada += 32;
		} else if (ciudad.equals("Bilbao")) {
			precioEntrada += 28;
		}
		if (rbTipoPista.isSelected()) {
			// de momento no incrementa nada
		} else if (rbTipoGrada.isSelected()) {
			precioEntrada += precioEntrada * 0.20;
		} else if (rbTipoPalco.isSelected()) {
			precioEntrada += precioEntrada * 0.35;
		} else {
			mensajeValidar("Elije una pista");
			return;
		}
		if (cbPulcera.isSelected()) {
			precioEntrada += 5;
		}
		precioTotal = precioEntrada * entradas;

		JOptionPane.showMessageDialog(frame, "Precio X entrada: " + precioEntrada + "\nPrecio total: " + precioTotal);
	}

	public void mensajeValidar(String mensaje) {
		JOptionPane.showMessageDialog(frame, mensaje, "Advertencia", JOptionPane.WARNING_MESSAGE);
	}

	public static void main(String[] args) {
		new Concierto();
	}

	private static void configurarLabel(JLabel label, int ancho, int alto, int alineacion) {

		label.setPreferredSize(new Dimension(ancho, alto));

		label.setHorizontalAlignment(alineacion);
	}
}