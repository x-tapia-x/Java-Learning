package src;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SarmientoEdwinRA2RA3_v2 {

	public static void main(String[] args) {
		int contador = 0, num_emple;
		long horatrabajadas = 0, minutostrabajados;
		String codigoemple;
		boolean validarcod = true, formatohora = false;
		String horasentrada, horasalida;
		LocalTime horae = null, horasa = null;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("HH:mm");
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("Introduce tu codigo de empleado: ");
			codigoemple = sc.nextLine();
			try {
				String numcorrecto = codigoemple.substring(3, codigoemple.length());
				// no sé excatamente que quisiste hacer aquí pero ese no es el error que aplica,
				// si quieres comprobar que esos sean números seria
				num_emple = Integer.parseInt(numcorrecto);
				// eso lanzaria el error que si el número tiene un caracter y no digitos y
				// lanzaria la excepcion NumberFormatException e

				// luego para que ese número esté entre 100 y 500
				if (num_emple >= 100 && num_emple <= 500) {
					// es aquí donde debes poner el validarcod, SOLO SI LO ANTERIOR FUNCIONA, si lo
					// pones después del catch eso se ejecuta siempre
					validarcod = validarcodigo(codigoemple); // falta corregir el contenido de la función
					// ahora el problema está que la variable validarcod no está inicializada, en la
					// linea donde la declaras le ponemos true
				}
			} catch (InputMismatchException e) {
				// esta excepción nunca se produce, no la tienes que controlar
				System.out.println("Número incorrecto");
				System.out.println("error: " + e.getMessage());
			} catch (NumberFormatException e) {
				System.out.println("Error en el número de empleado");
			}

			// en lugar de perder el tiempo en crear una variable para poner lo que retorne
			// la funcion que sabemos que es booleana y puede retornar true o false, lo
			// podrías poner directamente en el while así:
			// while (!validarcodigo(codigoemple))

			// está bien pero así te ahorras el crear una variable jaja
			// validarcod = validarcodigo(codigoemple);
			// lo comento porque no es aquí donde debe estar
		} while (!validarcod);

		// falta corregir de aquí a bajo
		for (int i = 1; i <= 5; i++) {
			do {
				System.out.println("Introduce tu hora de entrada en el dia " + i);
				horasentrada = sc.nextLine();
				System.out.println("Introduce tu hora de salida en el dia " + i);
				horasalida = sc.nextLine();

				try {
					horae = LocalTime.parse(horasentrada, patron);
					horasa = LocalTime.parse(horasalida, patron);
					formatohora = true;
				} catch (DateTimeParseException e) {
					System.out.println("Formato de hora incorrecta");
				}
			} while (horasa.isBefore(horae) || formatohora == false);

		}
		try {
			horatrabajadas = calculaHoras(horae, horasa, codigoemple);
		} catch (EdwinException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
			contador++;
		}
		minutostrabajados = calculaMinutos(horae, horasa);
		System.out.println(
				"Has trabajado un total de : " + horatrabajadas + " horas" + " y " + minutostrabajados + " minutos");
		System.out.println("Has cumplido un total de : " + contador + " incidencias");

	}

	public static boolean validarcodigo(String codigoemple) {
		assert (codigoemple.substring(0, 2).equalsIgnoreCase("MKT")
				|| codigoemple.substring(0, 2).equalsIgnoreCase("DES")
				|| codigoemple.substring(0, 2).equalsIgnoreCase("RRH")) : "Error en el departamento";
		if (codigoemple.length() == 6 || codigoemple.length() == 7)
			return true;
		String r = codigoemple.substring(0, 2);
		String regex = "^(mkt||des||rrh)[a-zA-Z]";
		if (r.matches(regex))
			return true;
		String p = codigoemple.substring(4, 6);
		String regex2 = "^[0-9]{100,500}$";
		if (codigoemple.charAt(3) == 0 && p.matches(regex2))
			return true;
		String e = codigoemple.substring(3, 5);
		String regex3 = "^[0-9]{100,500}$";
		if (e.matches(regex3))
			return true;

		return false;
	}

	public static long calculaHoras(LocalTime horae, LocalTime horasa, String codigoemple) throws EdwinException {
		long horastrabajadas = ChronoUnit.HOURS.between(horae, horasa);
		if ((codigoemple.substring(0, 2).equalsIgnoreCase("MKT") && horae.isBefore(LocalTime.of(10, 0))
				&& horasa.isBefore(LocalTime.of(18, 0)))
				|| (codigoemple.substring(0, 2).equalsIgnoreCase("DES") && horae.isBefore(LocalTime.of(8, 30))
						&& horasa.isBefore(LocalTime.of(16, 0)))
				|| (codigoemple.substring(0, 2).equalsIgnoreCase("RRH") && horae.isBefore(LocalTime.of(9, 0))
						&& horasa.isBefore(LocalTime.of(16, 30))))
			throw new EdwinException("Te has salido de las horas permitidas, se te contabilizaran solo 6 horas");
		return horastrabajadas;
	}

	public static long calculaMinutos(LocalTime horae, LocalTime horasa) {
		long minutostrabajados = ChronoUnit.MINUTES.between(horae, horasa);
		return minutostrabajados;

	}
}
