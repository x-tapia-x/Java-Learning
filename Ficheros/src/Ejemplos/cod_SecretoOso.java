package Ejemplos;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class cod_SecretoOso {

	public static void main(String[] args) {
		Path entrada = Paths.get("ososconmensaje.jpg");
		Path salida = Paths.get("mensaje.txt");
		// Array de bytes para leer todos los bytes del archivo
		InputStream istream = null;
		OutputStream ostream = null;
		int c;
		int cont = 0;
		boolean leer = false;
		char letra;
		String mensajeSecreto = "";
		try {
			// InputStream y OutputStream de java.io nos permiten trabajar byte a byte
			// Los generamos de forma eficiente utilizando java.nio
			istream = Files.newInputStream(entrada);
			ostream = Files.newOutputStream(salida);
			while ((c = istream.read()) != -1) {
				letra = (char) c;
				if (leer) {
					mensajeSecreto += letra;
					ostream.write((char) letra);
				}
				if (letra == '>') {
					cont++;
					if (cont == 2) {
						leer = true;
					}
				} else {
					if (cont == 1) {
						cont = 0;
					}
				}
				
				// Escribimos todos los bytes en el archivo salida
				// Despu�s de ejecutar comprobar que es igual a entrada
			}
			System.out.println("Mensaje: ");
			System.out.println(mensajeSecreto);
			istream.close();
			ostream.close();
		} catch (IOException io) {
			System.err.println(io);
		}
	}

}
