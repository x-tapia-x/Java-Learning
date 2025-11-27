package ejerciciosFechas;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_07 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int dia, mes, año;
		long edad;
		LocalDate fechaNac, fechaAct = LocalDate.now();
		System.out.println("FECHA DE NACIMIENTO");
		System.out.print("Dia: ");
		dia = sc.nextInt();
		System.out.print("Mes: ");
		mes = sc.nextInt();
		System.out.print("Año: ");
		año = sc.nextInt();
		fechaNac = LocalDate.of(año, mes, dia);

		edad = ChronoUnit.YEARS.between(fechaNac, fechaAct);

		System.out.println("Tienes " + edad + " años");

		sc.close();
	}
}
