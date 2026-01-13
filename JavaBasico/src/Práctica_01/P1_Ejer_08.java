package Práctica_01;

public class P1_Ejer_08 {
	/*
	 * Programa que dada una variable t que contiene un tiempo en segundos, nos
	 * muestre dicho tiempo expresado en horas, minutos y segundos.
	 */

	public static void main(String[] args) {
		int t, hrs, min, secs, tt;
		t = 28761;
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
	}
}
