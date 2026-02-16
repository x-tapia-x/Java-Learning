package Practica_15.Colec_Ejer_08;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_08 {
	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static HashMap<String, Vehiculo> vehiculos = new HashMap<String, Vehiculo>();

	public static void main(String[] args) {

		String matricula, modelo, marca;
		int año, categoria, maxVehiculos = 0;
		double precioAlquiler;

		vehiculos.put("1111AAA", new Vehiculo("1111AAA", "Uva", "Uno", 2004, 1));
		vehiculos.put("2222BBB", new Vehiculo("2222BBB", "Seat", "Cinco", 2006, 1));
		vehiculos.put("3333CCC", new Vehiculo("3333CCC", "Ford", "Cuatro", 2003, 2));
		vehiculos.put("4444DDD", new Vehiculo("4444DDD", "Citroen", "Seis", 2008, 1));
		vehiculos.put("5555FFF", new Vehiculo("5555FFF", "Ford", "Uno", 2006, 2));

		// String matricula, String modelo, String marca, int añoMatricula, int
		// categoria
		for (int i = 0; i < maxVehiculos; i++) {
			do {
				matricula = pedirMatricula();
				if (!validarMatricula(matricula)) {
					System.out.println("Formato de matricula Incorrecto");
				}
			} while (!validarMatricula(matricula));
			if (vehiculos.containsKey(matricula)) {
				System.out.println("Ya existe");
			} else {
				System.out.print("Modelo: ");
				modelo = sc.nextLine();
				System.out.print("Marca: ");
				marca = sc.nextLine();
				año = pedirEntero("Año: ");
				do {
					categoria = pedirEntero("Categoria: ");
					if (categoria != 1 && categoria != 2) {
						System.out.println("Categótica no válida(1-2)");
					}

				} while (categoria != 1 && categoria != 2);
				vehiculos.put(matricula, new Vehiculo(matricula, modelo, marca, año, categoria));
				System.out.println("Vehiculo agregado");
				sc.nextLine();
			}
		}
		for (String v : vehiculos.keySet()) {
			System.out.println(v + ": " + vehiculos.get(v));
		}

		int opcion, pos;
		do {
			System.out.println("Qué quieres hacer ahora? ");
			System.out.println("1. Alquilar");
			System.out.println("2. Devolver");
			System.out.println("3. Ver info");
			System.out.println("4. Info general");
			System.out.println("5. Salir");
			do {
				System.out.print("Opción: ");
				opcion = sc.nextInt();
				if (opcion > 5 || opcion < 1) {
					System.out.println("Opcion no válida");
				}
			} while (opcion > 5 || opcion < 1);
			switch (opcion) {
			case 1:
				sc.nextLine();
				matricula = pedirMatricula();
				if (vehiculos.containsKey(matricula)) {
					int dias = pedirEntero("Dias a alquilar: ");
					precioAlquiler = vehiculos.get(matricula).alquilarVehiculo(dias);
					if (precioAlquiler == 0) {
						System.out.println("No se ha podido alquilar");
					} else {
						System.out.println("Alquilado a: " + precioAlquiler + " €");
					}
				} else {
					System.out.println("Matricula no encontrada");
				}
				break;
			case 2:
				sc.nextLine();
				matricula = pedirMatricula();
				if (vehiculos.containsKey(matricula)) {
					if (vehiculos.get(matricula).devolverVehiculo()) {
						System.out.println("Vehiculo devuelto");
					} else {
						System.out.println("Error: Vehiculo no está alquilado");
					}
				} else {
					System.out.println("Matricula no entrada");
				}
				break;
			case 3:
				sc.nextLine();
				matricula = pedirMatricula();
				if (vehiculos.containsKey(matricula)) {
					System.out.println(vehiculos.get(matricula).toString());;
				} else {
					System.out.println("Matricula no entrada");
				}
				break;
			case 4:
				for (String mat : vehiculos.keySet()) {
					System.out.println("matricula: " + mat);
					System.out.println("Vehiculo: " + vehiculos.get(mat));
				}
				break;
			case 5:
				break;
			}
		} while (opcion != 5);

		System.out.println("Vehiculos alquilados: " + Vehiculo.getVehiculosAlq());
		System.out.println("Ganancia Total: " + Vehiculo.getGananciasTotales());
		System.out.println("==== Fin del programa ====");
	}

	public static boolean validarMatricula(String matricula) {
		if (matricula.length() != 7)
			return false;
		String dig = matricula.substring(0, 4);

		try {
			int nums = Integer.parseInt(dig);
		} catch (NumberFormatException e) {
			return false;
		}

		String cadena = matricula.substring(4, matricula.length());
		for (int i = 0; i < cadena.length(); i++) {
			switch (cadena.charAt(i)) {
			case 'A':
			case 'E':
			case 'I':
			case 'O':
			case 'U':
			case 'Ñ':
			case 'Q':
				return false;
			}

			// if (!matricula.matches("^\\d{4}[BCDFGHJKLMNPRSTVWXYZ]{3}$"))
			// return false;
		}
		return true;
	}

	public static String pedirMatricula() {
		String matricula;
		System.out.print("Matricula: ");
		matricula = sc.nextLine().toUpperCase();
		return matricula;
	}

	public static int pedirEntero(String mensaje) {
		int numero = 0;
		boolean correcto = false;
		do {
			System.out.print(mensaje);
			try {
				numero = sc.nextInt();
				correcto = true;
			} catch (InputMismatchException e) {
				System.out.println("No es un Entero");
				sc.nextLine();
			}
		} while (!correcto);
		return numero;
	}

}
