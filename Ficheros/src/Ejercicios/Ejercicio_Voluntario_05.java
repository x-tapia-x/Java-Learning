package Ejercicios;

import static java.nio.file.StandardOpenOption.CREATE;
import static java.nio.file.StandardOpenOption.TRUNCATE_EXISTING;
import static java.nio.file.StandardOpenOption.WRITE;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_Voluntario_05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Path file = Paths.get("usuariosXML.txt");
		Charset charset = Charset.forName("UTF-8");
		String usuario;
		String nombre, password;
		int minutos;
		try {
			BufferedWriter writer = Files.newBufferedWriter(file, charset, CREATE, WRITE, TRUNCATE_EXISTING);
			do {
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				if (!nombre.equalsIgnoreCase("FIN")) {
					System.out.print("Password: ");
					password = sc.nextLine();
					System.out.print("Minutos conectado: ");
					minutos = sc.nextInt();
					sc.nextLine();
					usuario = "<usuario>\n" + "<nombre>" + nombre + "</nombre>\n" + "<password>" + password
							+ "</password>\n" + "<conexion>" + minutos + "</conexion>\n" + "</usuario>";
					writer.write(usuario);
					writer.newLine();
				}
			} while (!nombre.equalsIgnoreCase("FIN"));

			writer.close();
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

}
