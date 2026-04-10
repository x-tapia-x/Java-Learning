package ejercicios.Ejer_01;

import java.util.ArrayList;
import java.util.LinkedList;

public class Main {

	public static void main(String[] args) {
		double[] n1 = { 1, 2.3, 3 };
		ArrayReales numeros = new ArrayReales(n1);
		double[] n2 = { 15, 7, 9 };
		ArrayReales numeros2 = new ArrayReales(n2);
		double[] n3 = { 0.4, 2.3, 3.7 };
		ArrayReales numeros3 = new ArrayReales(n3);

		ArrayList<ArrayReales> listaNumeros = new ArrayList<ArrayReales>();
		listaNumeros.add(numeros);
		listaNumeros.add(numeros2);
		listaNumeros.add(numeros3);
		for (ArrayReales arrayReales : listaNumeros) {
			System.out.println(arrayReales);
			System.out.println("Minimo:" + arrayReales.minimo());
			System.out.println("Minimo:" + arrayReales.maximo());
			System.out.println("Minimo:" + arrayReales.sumatorio());
		}

	}

}
