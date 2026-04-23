package gestoresDeDisposición.BoxLayout;

import java.awt.*;
import javax.swing.*;

public class EjemploBoxHorizontalBox extends Frame {
	Button botones[];

	public EjemploBoxHorizontalBox() {
		botones = new Button[5];

		// Crear un Box con alineación horizontal
		Box cajaHorizontal = Box.createHorizontalBox();

		// Crear botones y añadirlos al Box
		for (int i = 0; i < 5; i++) {
			botones[i] = new Button("Botón " + (i + 1));
			cajaHorizontal.add(botones[i]);
		}

		// Añadir el Box al contenedor principal
		add(cajaHorizontal, BorderLayout.NORTH);
		setSize(400, 400);
		setVisible(true);
	}

	public static void main(String argvs[]) {
		new EjemploBoxHorizontalBox();
	}
}
