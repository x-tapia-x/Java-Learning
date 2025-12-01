package trimestre_2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Exam_2024_paquetes_y_Excepciones {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		sc.useLocale(Locale.ENGLISH);
		LocalDate fecha;
		long edad;
		String tipoAbono, nombreUser, contraseña;
		double importe = 0;

		fecha = pedirFecha();
		LocalDate fechaHoy = LocalDate.now();
		edad = ChronoUnit.YEARS.between(fecha, fechaHoy);

		System.out.println("Tu edad es: " + edad);

		System.out.println("Tipo de Abono: ");
		System.out.println(" - Normal");
		System.out.println(" - Familiar");
		System.out.println(" - VIP");
		do {
			System.out.print("Elige un tipo: ");
			tipoAbono = sc.nextLine();
			tipoAbono = tipoAbono.toUpperCase();
			System.out.println(tipoAbono);
			assert tipoAbono.equalsIgnoreCase("Normal") || tipoAbono.equalsIgnoreCase("Familiar")
					|| tipoAbono.equalsIgnoreCase("VIP") : "Tipo mal introducido";
			if (!validarTipoAbono(tipoAbono)) {
				System.out.println("Tipo no válido");
			}
		} while (!validarTipoAbono(tipoAbono));

		do {
			System.out.println("Nombre de usuario: ");
			nombreUser = sc.nextLine();
			if (validarNombreUsuario(nombreUser)) {
				System.out.println("Nombre de usuario no válido");
			}
		} while (validarNombreUsuario(nombreUser));

		try {
			importe = calcularImporte(edad, tipoAbono);

			System.out.println("Importe: " + importe);

			contraseña = generarContraseña(tipoAbono);
			System.out.println("Contraseña: " + contraseña);
		} catch (geisonTapiaException e) {
			System.out.println("Se ha producido un error al calcular el importe");
			System.out.println(e.getMessage());
		}
	}

	public static LocalDate pedirFecha() {
		LocalDate fecha = null;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");

		String fechaString;
		boolean correcto = false;

		do {
			System.out.print("Fecha de Nacimiento (dd/mm/aaaa): ");
			fechaString = sc.nextLine();
			try {
				fecha = LocalDate.parse(fechaString, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcto);

		return fecha;
	}

	public static boolean validarTipoAbono(String tipo) {
		if (tipo.equalsIgnoreCase("Normal")) // al hacerse afuera la conversion a mayusculas el ignoreCase ya no aplica
												// aqui, pero igual lo pongo
			return true;
		if (tipo.equalsIgnoreCase("Familiar"))
			return true;
		if (tipo.equalsIgnoreCase("VIP"))
			return true;
		return false;
	}

	public static boolean validarNombreUsuario(String nombreUser) {
		String regex = "^[A-Za-z][0-9a-zA-Z]{4,7}$";
		if (nombreUser.matches(regex)) {
			return false;
		}
		return true;
	}

	public static double calcularImporte(long edad, String tipoAbono) throws geisonTapiaException {
		assert tipoAbono.equalsIgnoreCase("Normal") || tipoAbono.equalsIgnoreCase("Familiar")
				|| tipoAbono.equalsIgnoreCase("VIP") : "Tipo mal introducido";
		double importe = 0;
		final double importeNormal = 10, importeFamiliar = 30, importeVIP = 50;

		if (tipoAbono.equalsIgnoreCase("Normal")) {
			importe = importeNormal;
		} else {
			if (tipoAbono.equalsIgnoreCase("Familiar")) {
				importe = importeFamiliar;
			} else {
				importe = importeVIP;
			}
		}

		if (edad >= 65) {
			importe -= importe * 0.2;
		} else {
			if (edad < 18) {
				importe -= importe * 0.1;
			}
		}

		if (tipoAbono.equalsIgnoreCase("Familiar") && edad < 18) {
			throw new geisonTapiaException("Edad no válida para la familiar");
		}

		return importe;
	}

	public static String generarContraseña(String tipoAbono) {
		String contraseña = null;
		Random r = new Random();
		contraseña = tipoAbono.substring(0, 2);
		for (int i = 1; i <= 5; i++) {
			contraseña += r.nextInt(10);
		}
		return contraseña;
	}
}
