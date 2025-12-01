package ejerciciosFechasFormateadas;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		long minsEntreHoras;
		LocalTime hora1 = null, hora2 = null, hrMenor = null, hrMayor = null;

		boolean correcto = false;
		String hora1S, hora2S;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("HH:mm:ss");
		do {
			System.out.print("Hora (hh:mm:ss): ");
			hora1S = sc.nextLine();
			try {
				hora1 = LocalTime.parse(hora1S, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Hora incorrecta");
			}
		} while (!correcto);

		correcto = false; // se vuelve a inicializar correcto para el siguiente bucle
		do {
			System.out.print("Otra Hora (HH:mm:ss): ");
			hora2S = sc.nextLine();
			try {
				hora2 = LocalTime.parse(hora2S, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Hora incorrecta");
			}
		} while (!correcto);

		if (hora1.isAfter(hora2)) {
			hrMenor = hora2;
			hrMayor = hora1;
		} else {
			hrMenor = hora1;
			hrMayor = hora2;
		}

		minsEntreHoras = ChronoUnit.MINUTES.between(hora1, hora2);
		System.out.println("Entre la hora: " + hrMenor + " y " + hrMayor + " hay " + minsEntreHoras + " minutos");
		System.out.println(hora1.format(DateTimeFormatter.ofPattern("HH:mm a")));
		sc.close();
	}
}
