package Ejercicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_07 {

	static String rutaActual = System.getProperty("user.dir") + "/DirectorioPadre/";

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(System.getProperty("user.dir"));

		System.out.print("Fichero: ");
		String fich = rutaActual + sc.nextLine();

		Path file = Paths.get(fich);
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
			System.out.println(contText);
			System.out.println(contCaracteres);
		} catch (IOException x) {
			System.err.format("IOException: %s%n", x);
		} finally {
			if (reader != null) {
				try {
					reader.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					System.out.println("Error");
				}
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
