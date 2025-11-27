package ejerciciosFechas;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int horas, minutos, segundos;
		long minsEntreHoras;
		LocalTime hora1 = null, hora2 = null, hrMenor = null, hrMayor = null;

		System.out.println(" --------------- Fecha 1 --------------- ");
		for (int i = 1; i <= 2; i++) {

			System.out.print("Hora: ");
			horas = sc.nextInt();
			System.out.print("Minutos: ");
			minutos = sc.nextInt();
			System.out.print("Segundos: ");
			segundos = sc.nextInt();

			if (i == 1) {
				hora1 = LocalTime.of(horas, minutos, segundos);
				System.out.println(" --------------- Fecha 2 --------------- ");
			} else {
				hora2 = LocalTime.of(horas, minutos, segundos);
			}
		}

		if (hora1.isAfter(hora2)) {
			hrMenor = hora2;
			hrMayor = hora1;
		} else {
			hrMenor = hora1;
			hrMayor = hora2;
		}

		minsEntreHoras = ChronoUnit.MINUTES.between(hora1, hora2);
		System.out.println("Entre la hora: " + hrMenor + " y " + hrMayor + " hay " + minsEntreHoras + " minutos");
		sc.close();
	}
}
