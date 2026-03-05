package trimestre_2.Exam_2023_ClasesArrays_Teatro;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class misFunciones {

	static Scanner sc = new Scanner(System.in);

	public static LocalDate pedirFecha() {
		LocalDate fecha = null;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		String fechaString;
		boolean correcto = false;
		do {
			System.out.print("Anota una fecha: ");
			fechaString = sc.nextLine();
			try {
				fecha = LocalDate.parse(fechaString, patronFecha);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcto);
		return fecha;
	}

	public static LocalDate pedirFechaFormateada(String patron) {
		LocalDate fecha = null;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern(patron);
		String fechaString;
		boolean correcto = false;
		do {
			System.out.print("Anota una fecha: ");
			fechaString = sc.nextLine();
			try {
				fecha = LocalDate.parse(fechaString, patronFecha);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcto);
		return fecha;
	}

	public static int pedirEntero() {
		int numero = 0;
		boolean correcto = false;
		do {
			System.out.print("Anota un número: ");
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

	public static int pedirEntero2(String mensaje) {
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
	
	// pedir decimal
	public static double pedirDecimal() {
		sc.useLocale(Locale.ENGLISH);

		double numero = 0;
		boolean correcto = false;
		do {
			System.out.print("Anota un número: ");
			try {
				numero = sc.nextDouble();
				correcto = true;
			} catch (InputMismatchException e) {
				System.out.println("No es un Decimal");
				sc.nextLine();
			}
		} while (!correcto);
		return numero;
	}

	// pedir char
	/*
	 * public static char pedirChar() { char letra = 0; boolean correcto = false;
	 * sc.nextLine(); do { System.out.print("Anota un Caracter: "); try { letra =
	 * sc.nextLine().charAt(0); correcto = true; } catch (InputMismatchException e)
	 * { System.out.println("No es un Caracter"); sc.nextLine(); } } while
	 * (!correcto); return letra; }
	 */

	// pedir String

	// pedir hora
	public static LocalTime pedirHoraFormateada(String patron) {
		LocalTime hora = null;
		DateTimeFormatter patronHora = DateTimeFormatter.ofPattern(patron);
		String horaString;
		boolean correcto = false;
		do {
			System.out.print("Anota una Hora: ");
			horaString = sc.nextLine();
			try {
				hora = LocalTime.parse(horaString, patronHora);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Hora incorrecta");
			}
		} while (!correcto);
		return hora;
	}

	// pedir fecha y hora
	public static LocalDateTime pedirFechaHoraFormateada(String patron) {
		LocalDateTime fechaHora = null;
		DateTimeFormatter patronFechaHora = DateTimeFormatter.ofPattern(patron);
		String fechaHoraString;
		boolean correcto = false;
		do {
			System.out.print("Anota una Fecha Hora: ");
			fechaHoraString = sc.nextLine();
			try {
				fechaHora = LocalDateTime.parse(fechaHoraString, patronFechaHora);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha Hora incorrecta");
			}
		} while (!correcto);
		return fechaHora;
	}

	public static boolean validarFecha(int dia, int mes, int año) {
		switch (mes) {
		case 4:
		case 6:
		case 9:
		case 11:
			if (dia < 1 || dia > 30) {
				return false;
			}
			break;
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			if (dia < 1 || dia > 31) {
				return false;
			}
			break;
		case 2:
			if (esBisiesto(año)) {
				if (dia < 1 || dia > 29) {
					return false;
				}
			} else {
				if (dia < 1 || dia > 28) {
					return false;
				}
			}
			break;
		default:
			return false;
		}
		return true;
	}
	
	public static boolean validarDiaMes(int dia, int mes) {
		switch (mes) {
		case 4:
		case 6:
		case 9:
		case 11:
			if (dia < 1 || dia > 30) {
				return false;
			}
			break;
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			if (dia < 1 || dia > 31) {
				return false;
			}
			break;
		case 2:
				if (dia < 1 || dia > 29) {
					return false;
				}
			break;
		default:
			return false;
		}
		return true;
	}
	
	public static boolean esBisiesto(int año) {
		if (año % 4 == 0) {
			if (año % 100 == 0 && año % 400 != 0) {
				return false;
			}
		} else {
			return false;
		}
		return true;
	}
	// pedir boolean

}
