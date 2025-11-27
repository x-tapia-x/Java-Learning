package Práctica_02;

import java.util.Scanner;
import java.util.Locale;

public class P2_Ejer_01_03 {

	public static void main(String[] args) {
		Scanner entrada=new Scanner(System.in);
		entrada.useLocale(Locale.ENGLISH);
		
		double number1, number2, suma;
		System.out.print("Escribe un número: ");
		number1 = entrada.nextDouble();
		
		System.out.print("Escribe otro número: ");
		number2 = entrada.nextDouble();
		suma= number1 + number2;
		System.out.println(number1 + " + " + number2 + " = " + suma);

        entrada.close();  // Cerrar Scanner 
	}
}

