package Ejercicios;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_11_Codificar {

	public static void main(String[] args) {
		Path entrada = Paths.get("prueba1.txt");
		Path salida1 = Paths.get("cod1.txt");
		Path salida2 = Paths.get("cod2.txt");
		// Array de bytes para leer todos los bytes del archivo
		InputStream istream = null;
		OutputStream ostream1 = null;
		OutputStream ostream2 = null;
		int c, cont = 0;
		try {
			char letra;
			istream = Files.newInputStream(entrada);
			ostream1 = Files.newOutputStream(salida1);
			ostream2 = Files.newOutputStream(salida2);
			while ((c = istream.read()) != -1) {
				letra = Character.toLowerCase((char) c);
				cont++;
				if (cont % 2 != 0) {
					ostream1.write(c);
				} else {
					ostream2.write(c);
				}
			}
			istream.close();
			ostream1.close();
			ostream2.close();
		} catch (IOException io) {
			System.err.println(io);
		}
	}

}
