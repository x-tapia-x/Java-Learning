package Práctica_02;

import java.util.Scanner;

public class P2_Ejer_01_02 {

	public static void main(String[] args) {
		Scanner entrada=new Scanner(System.in);
		
		int edad, next;
		
		System.out.print("Escribe tu edad: ");
		edad = entrada.nextInt();
		
		next = edad + 1;
		System.out.println("Tu edad es: " + edad);
		System.out.println("Mi edad el próximo año es: " + next);
		System.out.println("");

        entrada.close();  // Cerrar Scanner 
	}
}
