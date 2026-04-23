package concierto;

import javax.swing.*;

import java.awt.Checkbox;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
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

		Image icono = Toolkit.getDefaultToolkit()
                .getImage(getClass().getResource("concierto.png"));

		frame.setIconImage(icono);

		ciudad = new JLabel("Ciudad: ");
		String[] ciudades = { "Madrid", "Santander", "Bilbao" };
		cbCiudad = new JComboBox<>(ciudades);

		numEntradas = new JLabel("Número de entradas: ");
		tfNumEntradas = new JTextField(10);

		tipoEntradas = new JLabel("Tipo de entrada: ");
		rbTipoPista = new JRadioButton("Pista");
		rbTipoGrada = new JRadioButton("Grada");
		rbTipoPalco = new JRadioButton("Palco");
		rbTipoPista.setBounds(100, 50, 100, 30);
		rbTipoGrada.setBounds(100, 50, 100, 30);
		rbTipoPalco.setBounds(100, 50, 100, 30);
		grupoTipo = new ButtonGroup();
		grupoTipo.add(rbTipoPista);
		grupoTipo.add(rbTipoGrada);
		grupoTipo.add(rbTipoPalco);

		codDescuento = new JLabel("Código de descuento: ");
		tfCodDescuento = new JTextField(10);

		cbPulcera = new JCheckBox("Pulcera");

		botonEnviar = new JButton("Enviar");

		// agregar
		frame.add(ciudad);
		frame.add(cbCiudad);
		frame.add(numEntradas);
		frame.add(tfNumEntradas);
		frame.add(tipoEntradas);
		frame.add(rbTipoPista);
		frame.add(rbTipoGrada);
		frame.add(rbTipoPalco);
		frame.add(codDescuento);
		frame.add(tfCodDescuento);
		frame.add(cbPulcera);

		// boton
		frame.add(botonEnviar);

		frame.setSize(350, 450);
		frame.setLayout(new GridLayout(0, 2));
		// frame.setLayout(new FlowLayout());
		frame.setVisible(true);
	}

	public void actionPerformed(ActionEvent e) {
		int num1 = 0, num2 = 0;
	}

	public static void main(String[] args) {
		new Concierto();
	}

}
