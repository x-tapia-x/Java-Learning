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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Ejercicio_Voluntario_06 {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		Path file = Paths.get("usuariosXML.txt");
		Charset charset = Charset.forName("UTF-8");
		String usuario;
		String dato, password;
		int minutos = -1, pos1, pos2;

		ArrayList<Usuario> usuarios = new ArrayList<Usuario>();

		String elementos[] = { "nombre", "password", "conexion" };
		// XML sigue un orden?
		String datos[] = new String[3];
		int cont;
		BufferedReader reader = null;
		if (!Files.exists(file)) {
			System.out.println("Archivo " + file.getFileName() + " no existe");
		} else {
			try {
				reader = Files.newBufferedReader(file, charset);
				String line = null;
				while ((line = reader.readLine()) != null) {
					if (line.equals("<usuario>")) {
						cont = 0;
						while (!(line = reader.readLine()).equals("</usuario>")) {
							pos1 = line.indexOf("<" + elementos[cont] + ">");
							pos2 = line.indexOf("</" + elementos[cont] + ">");
							// if (pos1 != -1 && pos2 != -1) {
							dato = line.substring(pos1 + (("<" + elementos[cont] + ">").length()), pos2);
							datos[cont] = dato;
							// }
							cont++;
						}
						usuarios.add(new Usuario(datos[0], datos[1], Integer.parseInt(datos[2])));
					}
				}

				for (Usuario u : usuarios) {
					System.out.println(u);
				}

				do {
					System.out.print("Usuario: ");
					usuario = sc.nextLine();
					if (!usuario.equalsIgnoreCase("FIN")) {
						int pos = -1;
						for (int i = 0; i < usuarios.size(); i++) {
							if (usuario.equals(usuarios.get(i).getNombre())) {
								pos = i;
								break;
							}
						}
						if (pos == -1) {
							System.out.println("Usuario no encontrado");
						} else {
							System.out.print("Password: ");
							password = sc.nextLine();
							if (usuarios.get(pos).comprobarContraseña(password)) {
								minutos = usuarios.get(pos).getMinsConectado();
								System.out.println("Conectado durante " + minutos + " minutos");
							} else {
								System.out.println("Contraseña incorrecta");
							}
						}
					}
				} while (!usuario.equalsIgnoreCase("FIN"));
				System.out.println(" -- FIN DEL PROGRAMA --");
			} catch (IOException e) {
				System.out.println("Error: " + e.getMessage());
			} finally {
				if (reader != null) {
					reader.close();
				}
			}
		}
	}
}
