package Práctica_04;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int timeSegundos, segundos, minutos, horas, hrs, mins, secs, time;

		System.out.print("Escribe los segundos pasados las 00:00 : ");
		timeSegundos = sc.nextInt();

		horas = timeSegundos / 3600;
		minutos = (timeSegundos / 60) % 60;
		segundos = timeSegundos % 60;

		System.out.println("Horas: " + horas);
		System.out.println("Minutos: " + minutos);
		System.out.println("Segundos: " + segundos);
		System.out.println(horas + ":" + minutos + ":" + segundos);

		System.out.println("----------------------------------");
		do {
			System.out.print("Escribe una hora(0-23): ");
			hrs = sc.nextInt();
		} while (hrs < 0 && hrs > 23);
		do {
			System.out.print("Escribe los minutos(0-59): ");
			mins = sc.nextInt();
		} while (hrs < 0 && hrs > 59);
		do {
			System.out.print("Escribe los segundos(0-59): ");
			secs = sc.nextInt();
		} while (hrs < 0 && hrs > 59);
		System.out.println("Hora insertada: " + hrs + ":" + mins + ":" + secs);

		time = hrs * 3600 + mins * 60 + secs;

		System.out.println("Pasado a segundos: " + time);
		sc.close();
	}
}
