package gestoresDeDisposición.BoxLayout;

import java.awt.*;
import javax.swing.*;

public class BoxLayout_ejer04_PAGE_AXIS extends Frame {
	Button botones[];

	public BoxLayout_ejer04_PAGE_AXIS() {
		botones = new Button[5];

		// Crear botones y añadirlos al Frame
		for (int i = 0; i < 5; i++) {
			botones[i] = new Button("Botón " + (i + 1));
			add(botones[i]);
		}

		// Configurar BoxLayout con PAGE_AXIS
		setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
		setSize(400, 400);
		setVisible(true);
	}

	public static void main(String argvs[]) {
		new BoxLayout_ejer04_PAGE_AXIS();
	}
}