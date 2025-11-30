package repaso_Excepciones;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ejer_39 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		boolean correcto = false;
		boolean mayor;
		do {
			System.out.print("¿Eres mayor de edad?: ");
			try {
				mayor = sc.nextBoolean();
				correcto = true;
			} catch (InputMismatchException e) {
				System.out.println("Dato no válido");
				sc.nextLine();
			}
		} while (!correcto);
		
		
		sc.close();
	}
}
