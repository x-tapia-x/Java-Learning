package ejerciciosFechas;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_06 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int dia, mes, año;
		String diaSemana;
		LocalDate fechaNac;
		System.out.println("FECHA DE NACIMIENTO");
		System.out.print("Dia: ");
		dia = sc.nextInt();
		System.out.print("Mes: ");
		mes = sc.nextInt();
		System.out.print("Año: ");
		año = sc.nextInt();

		fechaNac = LocalDate.of(año, mes, dia);

		diaSemana = fechaNac.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault());
		System.out.println("Has nacido el dia: " + diaSemana);
		sc.close();
	}
}
