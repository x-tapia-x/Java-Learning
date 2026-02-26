package Ejercicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_08 {

	static String rutaPrueba = "DirectorioPadre";

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		System.out.println(System.getProperty("user.dir"));

		System.out.print("Fichero: ");
		String fich = sc.nextLine();

		Path file = Paths.get(rutaPrueba, fich);
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;

		char letra;
		System.out.print("Letra a buscar: ");
		letra = sc.next().charAt(0);
		int contLetra = 0;

		try {
			reader = Files.newBufferedReader(file, charset);
			String line = null;
			while ((line = reader.readLine()) != null) {
				contLetra += contarCoincidenciaLetra(line, letra);
			}
			System.out.println("Coincidencia encontrada: " + contLetra);
		} catch (IOException x) {
			System.err.format("IOException: %s%n", x);
		} finally {
			reader.close();
		}
	}

	public static int contarCoincidenciaLetra(String linea, char letra) {
		int cont = 0;
		letra = Character.toUpperCase(letra);
		char l;
		for (int i = 0; i < linea.length(); i++) {
			l = Character.toUpperCase(linea.charAt(i));
			if (l == letra) {
				cont++;
			}
		}
		return cont;
	}
}
