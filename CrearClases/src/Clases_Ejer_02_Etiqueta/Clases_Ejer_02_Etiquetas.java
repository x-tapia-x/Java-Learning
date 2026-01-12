package Clases_Ejer_02_Etiqueta;

import java.util.Scanner;

public class Clases_Ejer_02_Etiquetas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		Etiqueta miEtiqueta = new Etiqueta();
		miEtiqueta.mostrarEtiqueta();

		char c;
		System.out.print("Escribe un caracter: ");
		c = sc.nextLine().charAt(0);
		miEtiqueta.setCaracter(c);
		miEtiqueta.mostrarEtiqueta();
	}

}
