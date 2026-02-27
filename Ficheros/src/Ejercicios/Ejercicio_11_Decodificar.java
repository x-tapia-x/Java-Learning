package Ejercicios;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_11_Decodificar {

	public static void main(String[] args) {
		Path entrada1 = Paths.get("cod1.txt");
		Path entrada2 = Paths.get("cod2.txt");
		Path salida = Paths.get("salida.txt");
		// Array de bytes para leer todos los bytes del archivo
		InputStream istream1 = null;
		InputStream istream2 = null;
		OutputStream ostream = null;
		int c1, c2, cont = 0;
		try {
			char letra;
			istream1 = Files.newInputStream(entrada1);
			istream2 = Files.newInputStream(entrada2);
			ostream = Files.newOutputStream(salida);
			while ((c1 = istream1.read()) != -1 && (c2 = istream2.read()) != -1) {
				ostream.write(c1);
				ostream.write(c2);
			}
			istream1.close();
			istream2.close();
			ostream.close();
		} catch (IOException io) {
			System.err.println(io);
		}
	}

}
