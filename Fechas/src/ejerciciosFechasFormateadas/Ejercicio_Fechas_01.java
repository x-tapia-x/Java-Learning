package ejerciciosFechasFormateadas;

import java.util.Locale;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.TextStyle;

public class Ejercicio_Fechas_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		LocalDate dated = LocalDate.now();

		int dia, mes, año, diaSemana;
		String diaSem;
		System.out.println(dated);

		System.out.println();
		dia = dated.getDayOfMonth();
		System.out.println("Dia: " + dia);

		mes = dated.getMonthValue();
		System.out.println("Mes: " + mes);

		año = dated.getYear();
		System.out.println("Año: " + año);

		diaSemana = dated.getDayOfWeek().getValue();
		diaSem = dated.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault());
		System.out.println("Dia de la semana: " + diaSemana + " --> " + diaSem);

		sc.close();
	}
}
