package repaso_Excepciones;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ejer_40 {
	
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		int number;
		number = pedirNúmero();
	}
	public static int pedirNúmero() {
		int num = 0;
		boolean correcto = false;
		do {
			System.out.print("Anota un número: ");
			try {
				num = sc.nextInt();
				correcto = true;
			} catch (InputMismatchException e) {
				System.out.println("Error: No es un Entero");
				sc.nextLine();
			}
		} while (!correcto);
		return num;
	}
	
}
