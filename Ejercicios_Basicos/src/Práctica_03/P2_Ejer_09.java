package Práctica_03;

import java.util.Locale;
import java.util.Scanner;

public class P2_Ejer_09 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int hrs, mins, secs;

		// Preguntar, pero me parece que hay que hacer un bucle que solo permita 24
		// horas
		// lo mismo con 60 minutos y 60 segundos
		System.out.print("Introduce la hora: ");
		hrs = sc.nextInt();
		while (hrs > 23 || hrs < 0) {
			System.out.print("Introduce la hora(1-23): ");
			hrs = sc.nextInt();
		}

		System.out.print("Introduce los minutos: ");
		mins = sc.nextInt();
		while (mins > 59 || mins < 0) {
			System.out.print("Introduce los minutos(0-59): ");
			mins = sc.nextInt();
		}

		System.out.print("Introduce los segundos: ");
		secs = sc.nextInt();
		while (secs > 59 || secs< 0) {
			System.out.print("Introduce los segundos (0-59): ");
			secs = sc.nextInt();
		}
		
		System.out.println("La hora es " + hrs + ":" + mins + ":" + secs);

		if (secs < 59) {
			secs++;
		} else {
			secs = 0;
			if (mins < 59) {
				mins++;
			} else {
				mins = 0;
				if (hrs < 23) {
					hrs++;
				} else {
					hrs = 0;
				}
			}
		}
		System.out.println(hrs + ":" + mins + ":" + secs);
		sc.close();
	}
}
