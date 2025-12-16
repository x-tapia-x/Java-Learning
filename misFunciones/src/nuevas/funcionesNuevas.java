package nuevas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class funcionesNuevas {
	static Scanner sc = new Scanner(System.in);

	// NullPointerException
	// ArithmeticException
	// NumberFormatException
	// ClassCastException
	// ArrayIndexOutOfBoundsException
	// StringIndexOutOfBoundsException
	// IndexOutOfBoundsException
	// ConcurrentModificationException
	// DateTimeException
	// DateTimeParseException
	// InputMismatchException
	// MissingResourceException
	// NoSuchElementException
	
	public static void main(String[] args) {

		LocalDate fecha;
		LocalTime hora;
		LocalDateTime fechaHora;

		fecha = pedirFecha("Fecha: ");
		System.out.println(fecha);

		hora = pedirHora("Hora: ");
		System.out.println(hora);

		fechaHora = pedirFechaHora("Fecha y hora: ");
		System.out.println(fechaHora);

		DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy/LL/dd HH:mm:ss");
		System.out.println(formato.format(fechaHora));
	}

	public static LocalTime pedirHora(String mensaje) {
		LocalTime hora = null;
		String horaS;
		boolean correcto = false;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("HH:mm");
		do {
			System.out.print(mensaje);
			horaS = sc.nextLine();
			try {
				hora = LocalTime.parse(horaS, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Hora incorrecta");
			}
		} while (!correcto);
		return hora;
	}

	public static LocalDate pedirFecha(String mensaje) {
		LocalDate fecha = null;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		String fechaString;
		boolean correcto = false;
		do {
			System.out.print(mensaje);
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

	public static LocalDateTime pedirFechaHora(String mensaje) {
		LocalDateTime fechaHora = null;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy HH:mm");
		String fechaHoraString;
		boolean correcto = false;
		do {
			System.out.print(mensaje);
			fechaHoraString = sc.nextLine();
			try {
				fechaHora = LocalDateTime.parse(fechaHoraString, patronFecha);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha Hora incorrecta");
			}
		} while (!correcto);
		return fechaHora;
	}
}
