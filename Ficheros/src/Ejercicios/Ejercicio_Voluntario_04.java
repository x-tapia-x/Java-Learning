package Ejercicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_Voluntario_04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;

		String palabra, ruta1;
		System.out.print("Palabra: ");
		palabra = sc.nextLine();

		System.out.print("Fichero: ");
		ruta1 = sc.nextLine();

		Path file1 = Paths.get(ruta1);

		if (!Files.exists(file1)) {
			System.out.println("No existe el fichero");
		} else {
			if (Files.isRegularFile(file1)) {
				int pos, cont = 0;
				try {
					reader = Files.newBufferedReader(file1, charset);
					String line = null;
					while ((line = reader.readLine()) != null) {
						pos = 0;
						while (pos != -1) {
							pos = line.indexOf(palabra, pos);
							if (pos != -1) {
								cont++;
								pos += palabra.length();
							}
						}
					}
					if (cont == 0) {
						System.out.println("No encontrada la palabra");
					} else {
						System.out.println("La palabra aparece " + cont + " veces");
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

}
