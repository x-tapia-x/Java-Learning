package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double nota1, nota2, nota3, media;
		System.out.print("Escribe una nota: ");
		nota1 = sc.nextDouble();
		
		System.out.print("Escribe la segunda nota: ");
		nota2 = sc.nextDouble();

		System.out.print("Escribe la tercera nota: ");
		nota3 = sc.nextDouble();

		media = (nota1+nota2+nota3)/3;
		System.out.println("Tu media es: "+media);
		sc.close(); // Cerrar Scanner
	}
}
