package repaso_Excepciones;

import java.util.Scanner;

public class ejer_37 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Introduce un número: ");
		String entrada = sc.nextLine();

		try {
			int num = Integer.parseInt(entrada);
			System.out.println("Número válido: " + num);
		} catch (NumberFormatException e) {
			System.out.println("Dato no válido");
		}

		sc.close();
	}
}
