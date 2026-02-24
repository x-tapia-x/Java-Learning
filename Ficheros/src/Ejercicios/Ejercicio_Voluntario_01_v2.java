package Ejercicios;

import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Ejercicio_Voluntario_01_v2 {

	static String rutaActual = System.getProperty("user.dir") + "/DirectorioPadre/";

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String ruta1, ruta2;
		Path dir1, dir2;

		System.out.print("Directorio 1: ");
		ruta1 = rutaActual + sc.nextLine();
		System.out.print("Directorio 2: ");
		ruta2 = rutaActual + sc.nextLine();

		dir1 = Paths.get(ruta1);
		dir2 = Paths.get(ruta2);
		int contIguales = 0;

		if (ruta1.equals(ruta2)) {
			System.out.println("Tienen que ser directorios diferentes");
			System.exit(0);
		}

		if (!Files.exists(dir1)) {
			System.out.println("No existe el directorio " + dir1.getFileName());
		} else {
			if (!Files.exists(dir2)) {
				System.out.println("No existe el directorio " + dir2.getFileName());
			} else {
				try {
					DirectoryStream<Path> stream1 = Files.newDirectoryStream(dir1);

					String nombre1, nombre2;
					int opt;

					for (Path path1 : stream1) {
						nombre1 = path1.getFileName().toString();
						DirectoryStream<Path> stream2 = Files.newDirectoryStream(dir2);
						for (Path path2 : stream2) {
							nombre2 = path2.getFileName().toString();
							if (nombre1.equals(nombre2)) {
								System.out.println("Repetido encontrado: " + path1.getFileName());
								System.out.println("Eliminar de: ");
								System.out.println("1) " + dir1.getFileName());
								System.out.println("2) " + dir2.getFileName());
								System.out.println("*) Ninguno");
								System.out.print("Opcion: ");
								opt = sc.nextInt();
								try {
									switch (opt) {
									case 1:
										Files.delete(path1);
										System.out.println("Eliminado de " + dir1.getFileName());
										break;
									case 2:
										Files.delete(path2);
										System.out.println("Eliminado de " + dir2.getFileName());
										break;
									default:
										System.out.println("No se elimina de ningun lado");
									}
								} catch (DirectoryNotEmptyException e) {
									System.out.println("Es un directorio no vacio, no se elimina");
								}
								contIguales++;
							}
						}
					}
					if (contIguales == 0) {
						System.out.println("No se han encontrado ficheros repetidos");
					}
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

	}

}
