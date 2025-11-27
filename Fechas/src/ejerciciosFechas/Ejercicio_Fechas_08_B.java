package ejerciciosFechas;

import java.time.LocalTime;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_08_B {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		LocalTime tiempo = LocalTime.now();
		LocalTime tiempoTermina;

		// está mal
		
		System.out.println(tiempo);

		tiempoTermina = tiempo.plusSeconds(60);
		System.out.println(tiempoTermina);

		do {
			tiempo = tiempo.plusSeconds(1);
			System.out.println(tiempo);
		} while (tiempo.isBefore(tiempoTermina));

		sc.close();
	}
}
