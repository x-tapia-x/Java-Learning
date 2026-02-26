package Ejercicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_07 {

	static String rutaPrueba = "DirectorioPadre";

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		System.out.println(System.getProperty("user.dir"));

		System.out.print("Fichero: ");
		String fich = sc.nextLine();

		Path file = Paths.get(rutaPrueba, fich);
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;

		int contCaracteres = 0;
		int contText = 0;

		try {
			reader = Files.newBufferedReader(file, charset);
			String line = null;
			while ((line = reader.readLine()) != null) {
				contText += line.length();
				contCaracteres += contarCaracteresLinea(line);
			}
			System.out.println("Incluido espacios: " + contText);
			System.out.println("Sin espacios: " + contCaracteres);
		} catch (IOException x) {
			System.err.format("IOException: %s%n", x);
		} finally {
			if (reader != null) {
				reader.close();
			}
		}
	}

	public static int contarCaracteresLinea(String linea) {
		int carac = 0;
		for (int i = 0; i < linea.length(); i++) {
			if (linea.charAt(i) != ' ') {
				carac++;
			}
		}
		return carac;
	}
}
