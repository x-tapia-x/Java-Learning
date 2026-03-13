package Ejercicios;

import static java.nio.file.StandardOpenOption.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class Ejercicio_Asignaturas {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);

		Path file;
		String ruta;
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;
		BufferedWriter writer = null;
		System.out.println("Elije una opción");
		System.out.println("1) Alumnos aprobados");
		System.out.println("2) Notas de un alumno");
		System.out.println("3) Arreglar notas");
		System.out.print("Opción: ");
		int opt = sc.nextInt();

		String DNI, nombre, apellido;
		Double nota;

		String[] datos;
		int pos;

		switch (opt) {
		case 1:
			sc.nextLine();
			System.out.print("Asignatura: ");
			ruta = sc.nextLine().toUpperCase() + ".info";
			file = Paths.get(ruta);
			if (!Files.exists(file)) {
				System.out.println("No existe");
			} else {
				ArrayList<Alumno2> alumnosProbados = new ArrayList<Alumno2>();
				try {
					reader = Files.newBufferedReader(file, charset);
					String line = null;
					while ((line = reader.readLine()) != null) {
						datos = line.split(",");
						if (datos.length == 4) {
							DNI = datos[0].trim();
							nombre = datos[1].trim();
							apellido = datos[2].trim();
							nota = Double.parseDouble(datos[3].trim());

							if (nota >= 5) {
								alumnosProbados.add(new Alumno2(DNI, nombre, apellido, nota));
							}
						} else {
							System.out.println("Datos incompletos");
						}
					}
					Iterator<Alumno2> it = alumnosProbados.iterator();
					while (it.hasNext()) {
						System.out.println(it.next());
					}
				} catch (IOException x) {
					System.err.format("IOException: %s%n", x);
				} finally {
					if (reader != null) {
						reader.close();
					}
				}
			}
			break;
		case 2:
			sc.nextLine();
			System.out.print("DNI alumno: ");
			String DNIbuscar = sc.nextLine();
			int cont = 0;

			DirectoryStream<Path> stream = Files.newDirectoryStream(Paths.get("."));
			for (Path path : stream) {
				ruta = path.toString();
				if (ruta.contains(".info")) {
					try {
						reader = Files.newBufferedReader(path, charset);
						String line = null;
						while ((line = reader.readLine()) != null) {
							datos = line.split(",");
							if (datos.length == 4) {
								DNI = datos[0].trim();
								nombre = datos[1].trim();
								apellido = datos[2].trim();
								nota = Double.parseDouble(datos[3].trim());
								if (DNIbuscar.equals(DNI)) {
									System.out.println(path.getFileName() + ": " + nota);
									cont++;
								}
							} else {
								System.out.println("Datos incompletos");
							}
						}
					} catch (IOException x) {
						System.err.format("IOException: %s%n", x);
					} finally {
						if (reader != null) {
							reader.close();
						}
					}
				} else {
					// System.out.println("No es una asig");
				}
			}
			if (cont == 0) {
				System.out.println("Alumno no encontrado");
			}
			break;
		case 3:
			sc.nextLine();
			System.out.print("Asignatura: ");
			ruta = sc.nextLine().toUpperCase() + ".info";
			file = Paths.get(ruta);
			if (!Files.exists(file)) {
				System.out.println("No existe");
			} else {
				LinkedList<Alumno2> alumnosOrdenados = new LinkedList<Alumno2>();
				try {
					reader = Files.newBufferedReader(file, charset);
					String line = null;
					while ((line = reader.readLine()) != null) {
						datos = line.split(",");
						if (datos.length == 4) {
							DNI = datos[0].trim();
							nombre = datos[1].trim();
							apellido = datos[2].trim();
							nota = Double.parseDouble(datos[3].trim());
							pos = buscarPos(alumnosOrdenados, nota);
							if (nota + 1 > 10) {
								alumnosOrdenados.add(pos, new Alumno2(DNI, nombre, apellido, nota));
							} else {
								alumnosOrdenados.add(pos, new Alumno2(DNI, nombre, apellido, ++nota));
							}
						} else {
							System.out.println("Datos incompletos");
						}
					}
					Iterator<Alumno2> it = alumnosOrdenados.iterator();
					Path fileW = Paths.get("Temporal.txt");
					writer = Files.newBufferedWriter(fileW, charset, CREATE, WRITE);
					String linea;
					while (it.hasNext()) {
						linea = it.next().datos();
						System.out.println(linea);
						writer.write(linea);
						writer.newLine();
					}
					Files.delete(file);
					Files.move(fileW, file);
				} catch (IOException x) {
					System.err.format("IOException: %s%n", x);
				} finally {
					if (reader != null) {
						reader.close();
					}
					if (writer != null) {
						writer.close();
					}
				}
			}
			break;
		default:
			break;
		}
	}

	public static int buscarPos(LinkedList<Alumno2> alumnos, Double nota) {
		for (int i = 0; i < alumnos.size(); i++) {
			if (alumnos.get(i).getNota() < 5) {
				return i;
			}
		}
		return alumnos.size();
	}
}
