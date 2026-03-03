package Ejercicios;

import static java.nio.file.StandardOpenOption.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_14 {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;

		String palabra, ruta1, ruta2;
		System.out.print("Palabra: ");
		palabra = sc.nextLine();

		System.out.print("Fichero 1: ");
		ruta1 = sc.nextLine();
		System.out.print("Fichero 2: ");
		ruta2 = sc.nextLine();

		if (ruta1.equals(ruta2)) {
			System.out.println("Los ficheros no pueden ser iguales");
		} else {
			Path file1 = Paths.get(ruta1);
			Path file2 = Paths.get(ruta2);
			if (!Files.exists(file1)) {
				System.out.println("NO existe el fichero 1");
			} else {
				if (!Files.exists(file2)) {
					System.out.println("NO existe el fichero 2");
					// si no existe se lo debe crear o algo?
				} else {
					BufferedWriter writer = Files.newBufferedWriter(file2, charset, APPEND);
					try {
						reader = Files.newBufferedReader(file1, charset);
						String line = null;

						int pos;
						while ((line = reader.readLine()) != null) {
							line = line.replace("Marzo", "");
							System.out.println(line);
							writer.write(line);
							writer.newLine();
						}
					} catch (IOException x) {
						System.err.format("IOException: %s%n", x);
					} finally {
						reader.close();
						writer.close();
					}
				}
			}
		}

	}

}
