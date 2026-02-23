package Ejercicios;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Ejercicio_00 {

	static int nivel;

	public static void main(String[] args) {
		// Crear 5 directorios principales
		String nombre = System.getProperty("user.dir");
		for (int i = 1; i <= 5; i++) {
			File dir = new File(nombre, "Dir" + i);
			crearCarpetaYContenido(dir, 2); // 2 niveles de subdirectorios
		}
	}

	// Método recursivo para crear carpetas, subcarpetas y archivos
	private static void crearCarpetaYContenido(File dir, int niveles) {

		if (!dir.exists())
			dir.mkdirs();

		nivel++;
		String[] tiposArchivo = {"archivo", "fichero", "documento"};
		
		try {
			// Crear 2 archivos de cada tipo en la carpeta actual
	        for (String tipo : tiposArchivo) {
	            for (int f = 1; f <= 2; f++) {
	                File archivo = new File(dir, tipo + nivel + "-" + f + ".txt");
	                if (!archivo.exists()) {
	                    try (FileWriter writer = new FileWriter(archivo)) {
	                        writer.write("Contenido de prueba en " + archivo.getName());
	                    }
	                }
	            }
	        }

			// Crear subdirectorios si quedan niveles
			if (niveles > 0) {
				for (int s = 1; s <= 2; s++) { // 2 subcarpetas por nivel
					File subdir = new File(dir, "SubDir" + nivel + "-" + s);
					crearCarpetaYContenido(subdir, niveles - 1);
				}
			}
		} catch (IOException e) {
			System.err.println("Error creando archivos en " + dir.getPath());
			e.printStackTrace();
		}
	}
}
