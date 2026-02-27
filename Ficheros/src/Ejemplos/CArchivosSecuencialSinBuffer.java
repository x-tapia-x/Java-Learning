package Ejemplos;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @descrition Clase que nos permite leer un archivo byte a byte de forma
 *             secuencial sin buffer
 */
public class CArchivosSecuencialSinBuffer {

	public static void main(String[] args) {
		Path entrada = Paths.get("prueba1.txt");
		Path salida = Paths.get("prueba2.txt");
		// Array de bytes para leer todos los bytes del archivo
		InputStream istream = null;
		OutputStream ostream = null;
		int c;
		try {
			char letra;
			// InputStream y OutputStream de java.io nos permiten trabajar byte a byte
			// Los generamos de forma eficiente utilizando java.nio
			istream = Files.newInputStream(entrada);
			ostream = Files.newOutputStream(salida);
			while ((c = istream.read()) != -1) {
				letra = Character.toLowerCase((char) c);
				// Escribimos todos los bytes en el archivo salida
				// Despu�s de ejecutar comprobar que es igual a entrada
				if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u') {
					ostream.write(c);
				}
			}
			istream.close();
			ostream.close();
		} catch (IOException io) {
			System.err.println(io);
		}
	}

}
