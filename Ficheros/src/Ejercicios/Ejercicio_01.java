package Ejercicios;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Ejercicio_01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String ruta, nombre;
		System.out.print("Ruta: ");
		ruta = sc.nextLine();
		System.out.print("Fichero: ");
		nombre = sc.nextLine();
		Path fichero = Paths.get(ruta + "/" + nombre);

		if (!Files.exists(fichero)) {
			System.out.println("No existe el fichero");
			System.exit(0);
		} else {
			for (int i = 0; i < fichero.getNameCount(); i++) {
				System.out.println(fichero.getName(i));				
			}
			// System.out.println(fichero.getParent());
		}
	}

}
