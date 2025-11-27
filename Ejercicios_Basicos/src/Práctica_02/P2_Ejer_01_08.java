package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_01_08 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		entrada.useLocale(Locale.ENGLISH);

		long t, secs;
		int hrs, min, tt;
		
		System.out.print("Escribe el tiempo en segundos: ");
		
		t = entrada.nextInt();
		tt = (int)t;
		hrs = (int)t / 60 / 60;
		min = (int)t / 60;
		secs = (int)t;
		
		System.out.println("Horas: "+hrs);
		System.out.println("Minutos: "+min);
		System.out.println("Segundos: "+secs);
		
		// CALCULAR TIEMPO
		t = t - hrs * 60 * 60;
		min = (int)t / 60;
		
		t = t - min * 60;
		secs = t;
		System.out.println(hrs + ":" + min + ":" + secs);
		
		// CALCULAR MÁS RÁPIDO
		t = tt;
	    hrs = (int)t / 3600; // horas completas.          
	    min = ((int)t % 3600) / 60; // minutos restantes después de quitar horas.
	    secs = t % 60; // segundos restantes después de quitar minutos.
		System.out.println(hrs + ":" + min + ":" + secs);
		
		entrada.close(); // Cerrar Scanner
	}
}
