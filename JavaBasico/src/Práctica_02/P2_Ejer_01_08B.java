package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_01_08B {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		entrada.useLocale(Locale.ENGLISH);

		int t, hrs, min, secs, tt;
		
		System.out.print("Escribe el tiempo en segundos: ");
		
		t = entrada.nextInt();
		tt = t;
		hrs = t / 60 / 60;
		min = t / 60;
		secs = t;
		
		System.out.println("Horas: "+hrs);
		System.out.println("Minutos: "+min);
		System.out.println("Segundos: "+secs);
		
		// CALCULAR TIEMPO
		t = t - hrs * 60 * 60;
		min = t / 60;
		
		t = t - min * 60;
		secs = t;
		System.out.println(hrs + ":" + min + ":" + secs);
		
		// CALCULAR MÁS RÁPIDO
		t = tt;
	    hrs = t / 3600; // horas completas.          
	    min = (t % 3600) / 60; // minutos restantes después de quitar horas.
	    secs = t % 60; // segundos restantes después de quitar minutos.
		System.out.println(hrs + ":" + min + ":" + secs);
		System.out.println(hrs + " horas \n" + min + " minutos \n" + secs + " segundos");

		entrada.close(); // Cerrar Scanner
	}
}
