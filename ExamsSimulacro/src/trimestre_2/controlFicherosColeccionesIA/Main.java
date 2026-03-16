package trimestre_2.controlFicherosColeccionesIA;

import static java.nio.file.StandardOpenOption.APPEND;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;
import java.util.Iterator;
import java.util.LinkedList;

public class Main {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		Path file = Paths.get("libros.txt");
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;
		BufferedWriter writer = null;
		int añoPublicacion;
		long ISBN;
		String titulo, autor;

		if (!Files.exists(file)) {
			System.out.println("No existe");
		} else {
			try {
				String line = null;
				String datos[];

				HashMap<Long, Libro> libros = new HashMap<Long, Libro>();
				LinkedList<Long> isbns = new LinkedList<Long>();
				reader = Files.newBufferedReader(file, charset);
				while ((line = reader.readLine()) != null) {
					datos = line.split(";");
					ISBN = Long.parseLong(datos[0]);
					titulo = datos[1];
					autor = datos[2];
					añoPublicacion = Integer.parseInt(datos[3]);
					// Examen IA Ficheros y Colecciones
					libros.put(ISBN, new Libro(ISBN, titulo, autor, añoPublicacion));
				}
				int opt;
				do {
					System.out.println("Opciones: ");
					System.out.println(" 1) Mostrar libros");
					System.out.println(" 2) Buscar libro ISBN");
					System.out.println(" 3) Añadir libro");
					System.out.println(" 4) Mostrar historial de búsquedas");
					System.out.println(" 5) Salir");
					do {
						System.out.print("Elije una opción: ");
						opt = sc.nextInt();
					} while (opt < 0 || opt > 5);
					switch (opt) {
					case 1:
						for (Long libro : libros.keySet()) {
							System.out.println(libros.get(libro));
						}
						break;
					case 2:
						System.out.print("ISBN: ");
						ISBN = sc.nextLong();
						if (libros.containsKey(ISBN)) {
							System.out.println(libros.get(ISBN));
							if (isbns.size() < 5) {
								isbns.add(ISBN);
							} else {
								if (isbns.size() == 5) {
									isbns.remove(0);
									isbns.add(ISBN);
								}
							}
						} else {
							System.out.println("Libro no encontrado");
						}
						break;
					case 3:
						System.out.print("ISBN: ");
						ISBN = sc.nextLong();
						sc.nextLine();
						if ((ISBN + "").matches("\\d{13}")) {
							System.out.print("Titulo: ");
							titulo = sc.nextLine();
							System.out.print("Autor: ");
							autor = sc.nextLine();
							if (autor.matches("[a-zA-Z ñáéíóúÁÉÍÓÚ]+")) {
								System.out.print("Año de publicación: ");
								añoPublicacion = sc.nextInt();
								if (añoPublicacion >= 1500 && añoPublicacion <= 2026) {
									libros.put(ISBN, new Libro(ISBN, titulo, autor, añoPublicacion));
									writer = Files.newBufferedWriter(file, charset, APPEND);
									System.out.println("Libro agregado con exito");
								} else {
									System.out.println("Error en el año");
								}
							} else {
								System.out.println("Autor no permitido");
							}
						} else {
							System.out.println("ISBN incorrecto");
						}
						break;
					case 4:
						Iterator<Long> it = isbns.iterator();
						while (it.hasNext()) {
							System.out.println(it.next());
						}
						break;
					case 5:
						System.out.println("FIN DEL PROGRAMA");
						break;
					}
				} while (opt != 5);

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
	}

}
