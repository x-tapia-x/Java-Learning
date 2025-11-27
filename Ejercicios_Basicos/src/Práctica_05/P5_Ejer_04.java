package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		
		int number, cont=0;
		
		System.out.print("Introduce un número: ");
		number = sc.nextInt();
		while(number>=0) {
				cont++;
				if(number>=0) {
					System.out.print("Introduce un número: ");
					number = sc.nextInt();
				}
		}
		
		System.out.println("Has introducido: "+cont+" números");
		
		sc.close();
	}
}
