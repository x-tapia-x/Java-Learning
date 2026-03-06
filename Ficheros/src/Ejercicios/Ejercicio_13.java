package Ejercicios;

import static java.nio.file.StandardOpenOption.CREATE;
import static java.nio.file.StandardOpenOption.TRUNCATE_EXISTING;
import static java.nio.file.StandardOpenOption.WRITE;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Ejercicio_13 {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		Path file = Paths.get("alumnos.txt");
		Path file2 = Paths.get("notasOrdenadas.txt");
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;

		ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
		String nombre;
		String primerApellido;
		Double nota;
		LocalDate fechaNacimiento;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");

		BufferedWriter writer = Files.newBufferedWriter(file2, charset, CREATE, WRITE, TRUNCATE_EXISTING);

		if (!Files.exists(file)) {
			System.out.println("Fichero no existe");
		} else {
			try {
				reader = Files.newBufferedReader(file, charset);
				String line = null;
				int pos;
				while ((line = reader.readLine()) != null) {
					String[] arrayDatos = line.split(",");
					try {
						nombre = arrayDatos[0];
						primerApellido = arrayDatos[1];
						nota = Double.parseDouble(arrayDatos[2]);
						fechaNacimiento = LocalDate.parse(arrayDatos[3], patron);

						pos = OrdenarNota(alumnos, nota);

						alumnos.add(pos, new Alumno(nombre, primerApellido, nota, fechaNacimiento));
					} catch (IndexOutOfBoundsException e) {
						System.out.println("Error: datos incompletos " + line);
					} catch (DateTimeParseException e) {
						System.out.println("Error: Fecha no válida " + line);
					} catch (NumberFormatException e) {
						System.out.println("Error: Nota no válida " + line);
					}
				}
				Iterator<Alumno> alums = alumnos.iterator();
				while (alums.hasNext()) {
					writer.write(alums.next().toString());
					writer.newLine();
				}
				System.out.println("Archivo con notas ordenadas CREADO");
			} catch (IOException x) {
				System.err.format("IOException: %s%n", x);
			} finally {
				reader.close();
				writer.close();
			}
		}
	}

	public static int OrdenarNota(ArrayList<Alumno> alumnos, double nota) {
		int i;
		for (i = 0; i < alumnos.size(); i++) {
			if (alumnos.get(i).getNota() < nota) {
				return i;
			}
		}
		return i;
	}
}
