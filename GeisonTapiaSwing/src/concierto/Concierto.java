package concierto;

import javax.swing.*;

import java.awt.Checkbox;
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

	Concierto() {

		// setTitle("Entradas Concierto");
		frame = new JFrame("Entradas Concierto");

		Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("concierto.png"));

		frame.setIconImage(icono);

		frame.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);

		/*** CIUDAD ***/
		ciudad = new JLabel("Ciudad: ");
		configurarLabel(ciudad, 100, 25, SwingConstants.LEFT);
		gbc.gridx = 0;
		gbc.gridy = 0;
		frame.add(ciudad, gbc);

		String[] ciudades = { "Madrid", "Santander", "Bilbao" };
		cbCiudad = new JComboBox<>(ciudades);
		gbc.gridx = 1;
		frame.add(cbCiudad, gbc);

		/*** NUMERO ENTRADAS ***/
		numEntradas = new JLabel("Número de entradas: ");
		gbc.gridx = 2;
		frame.add(numEntradas, gbc);
		configurarLabel(numEntradas, 100, 25, SwingConstants.LEFT);

		tfNumEntradas = new JTextField(3);
		gbc.gridx = 3;
		frame.add(tfNumEntradas, gbc);

		/*** TIPO ENTRADAS ***/
		tipoEntradas = new JLabel("Tipo de entrada: ");
		gbc.gridy = 1;
		gbc.gridx = 0;
		frame.add(tipoEntradas, gbc);
		configurarLabel(tipoEntradas, 100, 25, SwingConstants.LEFT);

		rbTipoPista = new JRadioButton("Pista");
		rbTipoGrada = new JRadioButton("Grada");
		rbTipoPalco = new JRadioButton("Palco");

		grupoTipo = new ButtonGroup();
		grupoTipo.add(rbTipoPista);
		grupoTipo.add(rbTipoGrada);
		grupoTipo.add(rbTipoPalco);

		/*** CODIGO DESCUENTO ***/
		codDescuento = new JLabel("Código de descuento: ");
		tfCodDescuento = new JTextField(10);

		cbPulcera = new JCheckBox("Pulcera");

		botonEnviar = new JButton("Enviar");
		botonEnviar.addActionListener(this);

		// boton
		frame.add(botonEnviar, gbc);

		frame.setSize(350, 450);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public void actionPerformed(ActionEvent e) {
		int num1 = 0, num2 = 0;
	}

	public static void main(String[] args) {
		new Concierto();
	}

	private static void configurarLabel(JLabel label, int ancho, int alto, int alineacion) {
		label.setPreferredSize(new Dimension(ancho, alto));
		label.setHorizontalAlignment(alineacion);
	}
}
