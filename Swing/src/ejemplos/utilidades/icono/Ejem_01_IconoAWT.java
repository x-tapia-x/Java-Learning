package ejemplos.utilidades.icono;

import java.awt.*;

import javax.swing.JFrame;

class Ejem_01_IconoAWT {
	Ejem_01_IconoAWT() {
		// Crear un frame (ventana) de AWT
		Frame frame = new Frame();

		// Obtener la imagen del icono utilizando Toolkit
		Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/Directorio/images.png"));

		// Establecer el icono en la barra de título
		frame.setIconImage(icono);

		// Configuración del frame
		frame.setLayout(null);
		frame.setSize(400, 400);
		frame.setVisible(true);
	}

	public static void main(String args[]) {
		new Ejem_01_IconoAWT();
	}
}
