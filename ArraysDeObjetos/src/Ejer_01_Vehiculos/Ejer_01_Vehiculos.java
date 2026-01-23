package Ejer_01_Vehiculos;

import java.util.Scanner;

public class Ejer_01_Vehiculos {
	static Scanner sc = new Scanner(System.in);
	static Vehiculo vehiculos[] = new Vehiculo[5];

	public static void main(String[] args) {

		String matricula, modelo, marca;
		int año, categoria;

		for (int i = 0; i < vehiculos.length; i++) {
			do {
				System.out.print("Matricula: ");
				matricula = sc.nextLine();
				matricula = matricula.toUpperCase();
				if (!validarMatricula(matricula)) {
					System.out.println("Formato de metricula Incorrecto");
				}
			} while (!validarMatricula(matricula));
			System.out.print("Modelo: ");
			modelo = sc.nextLine();
			System.out.print("Marca: ");
			marca = sc.nextLine();
			System.out.print("Año: ");
			año = sc.nextInt();
			do {
				System.out.print("Categoria: ");
				categoria = sc.nextInt();
			} while (categoria != 1 && categoria != 2);
			vehiculos[i] = new Vehiculo(matricula, modelo, marca, año, categoria);
			sc.nextLine();

		}
		boolean otraVez = false;
		do {
			miniMenu();
			System.out.println("¿Quieres elegir otra opcion?");
			otraVez = sc.nextBoolean();
		} while (otraVez);
	}

	public static void miniMenu() {
		int opcion;
		System.out.println("Qué quieres hacer ahora? ");
		System.out.println("1. Alquilar");
		System.out.println("2. Devolver");
		System.out.println("3. Ver info");
		System.out.println("4. Info general");
		System.out.println("5. Salir");
		do {
			opcion = sc.nextInt();
			if (opcion > 5 || opcion < 1) {
				System.out.println("Opcion no válida");
			}
		} while (opcion > 5 || opcion < 1);
		System.out.println("Anota la matricula: ");
		sc.nextLine();
		String matricula;
		matricula = sc.nextLine();
		Vehiculo v = obtenerVehiculo(matricula);

		switch (opcion) {
		case 1:
			System.out.println("Dias a alquilar");
			int dias = sc.nextInt();
			v.alquilarVehiculo(dias);
			break;
		case 2:
			if (v.devolverVehiculo()) {
				System.out.println("Vehiculo devuelto");
			} else {
				System.out.println("Error: Vehiculo no está alquilado");
			}
			break;
		case 3:
			v.infoVehiculo();
			break;
		case 4:
			break;
		case 5:
			System.out.println("Fin del programa");
			break;
		}

		System.out.println("Vehiculos alquilados: " + Vehiculo.getVehiculosAlq());
		System.out.println("Ganancia Total: " + Vehiculo.getGananciasTotales());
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

	public static Vehiculo obtenerVehiculo(String matricula) {
		for (int i = 0; i < vehiculos.length; i++) {
			if (vehiculos[i].getMatricula().equals(matricula)) {
				Vehiculo v = vehiculos[i];
				return v;
			}
		}
		return null;
	}
}
