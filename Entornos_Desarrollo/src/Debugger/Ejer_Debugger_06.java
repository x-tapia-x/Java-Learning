package Debugger;

import java.util.Scanner;

public class Ejer_Debugger_06 {
	public static void main(String[] args) {
		// TODO code application logic here
		int num, cont;
		char seguir;
		Scanner sc = new Scanner(System.in);

		do {
			cont = 1;
			System.out.print("Anota un número: ");
			num = sc.nextInt();
			while (cont <= 10) {
				mostrar(cont, num);
				cont++;
			}

			System.out.println("Quieres otra tabla?");
			sc.nextLine(); // Limpio buffer
			seguir = sc.nextLine().charAt(0);

		} while (seguir == 's' || seguir == 'S');
		sc.close();
	}

	public static void mostrar(int c, int n) {
		int m = c * n;
		System.out.println(n + " x " + c + " = " + m);
	}
}