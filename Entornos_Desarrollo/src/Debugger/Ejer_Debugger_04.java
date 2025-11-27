package Debugger;

import java.io.IOException;
import java.util.Scanner;

public class Ejer_Debugger_04 {
	public static void main(String[] args) throws IOException {
		// TODO code application logic here

		int num, div = 1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Hola");

		do {
			System.out.println("Anota un número");
			num = sc.nextInt();
		} while (num <= 0);

		System.out.println("\nSus divisores son:");

		while (div < num / 2) {
			if (num % div == 0)
				System.out.println(div);
			div++;
		}
		sc.close();
	}
}