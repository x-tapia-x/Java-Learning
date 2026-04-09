package ejemplos.basicos.jdesktoppane;

import java.awt.BorderLayout;
import java.awt.Container;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejem_02_JDesktopPane extends JFrame {
	public Ejem_02_JDesktopPane() {
		CustomDesktopPane desktopPane = new CustomDesktopPane();
		Container contentPane = getContentPane();
		contentPane.add(desktopPane, BorderLayout.CENTER);
		desktopPane.mostrarVentanas(desktopPane);

		setTitle("JDesktopPane con Interactividad");
		setSize(500, 500);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}

	public static void main(String args[]) {
		new Ejem_02_JDesktopPane();
	}
}

class CustomDesktopPane02 extends JDesktopPane {
	int numFrames = 3, x = 30, y = 30;

	public void mostrarVentanas(CustomDesktopPane02 dp) {
		for (int i = 0; i < numFrames; ++i) {
			JInternalFrame jframe = new JInternalFrame("Ventana Interna " + (i + 1), true, true, true, true);
			jframe.setBounds(x, y, 300, 150);

			Container c1 = jframe.getContentPane();
			JLabel label = new JLabel("Ventana " + (i + 1));
			JButton button = new JButton("Cerrar Ventana");

			button.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					jframe.dispose(); // Cerrar la ventana interna
				}
			});

			JPanel panel = new JPanel();
			panel.add(label);
			panel.add(button);

			c1.add(panel, BorderLayout.CENTER);
			dp.add(jframe);
			jframe.setVisible(true);

			y += 120;
		}
	}
}