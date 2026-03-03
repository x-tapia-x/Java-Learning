package Ejercicios;

import static java.nio.file.StandardOpenOption.APPEND;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio_13 {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		Path file = Paths.get("alumnos.txt");
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;

		ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
		String nombre;
		String primerApellido;
		Double nota;
		LocalDate fechaNacimiento;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");

		if (!Files.exists(file)) {
			System.out.println("Fichero no existe");
		} else {
			try {
				reader = Files.newBufferedReader(file, charset);
				String line = null;
				while ((line = reader.readLine()) != null) {
					String[] arrayDatos = line.split(",");
					nombre = arrayDatos[0];
					primerApellido = arrayDatos[1];
					nota = Double.parseDouble(arrayDatos[2]);
					fechaNacimiento = LocalDate.parse(arrayDatos[3], patron);

					alumnos.add(new Alumno(nombre, primerApellido, nota, fechaNacimiento));
					System.out.println(alumnos.getLast());
				}

			} catch (IOException x) {
				System.err.format("IOException: %s%n", x);
			} finally {
				reader.close();
			}
		}

		// ordena solo el ArrayList? o luego el arrayLis volcar en el fichero?
	}

	public static void ordenarArray() {

	}
}
