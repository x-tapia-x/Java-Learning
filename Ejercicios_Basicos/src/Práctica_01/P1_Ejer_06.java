package Práctica_01;

public class P1_Ejer_06 {
	/*
	 * Programa en el que declaramos las variables edad, estudios, ingresos (decidir
	 * cuál es el tipo de dato más adecuado para cada una) y les damos una valor.
	 * Almacenar en una variable booleana jasp el valor: Verdadero si la edad es
	 * inferior a 28, el nivel de estudios es mayor que tres y los ingresos superan
	 * los 28.000 € Falso en caso contrario
	 */

	public static void main(String[] args) {
		int edad, nivelEstudios;
		double ingresos;
		boolean jasp = false;
		edad = 21;
		nivelEstudios = 4;
		ingresos = 28000.21;

		// System.out.println("Edad: " + edad);
		// System.out.println("Estudios: " + nivelEstudios);
		// System.out.println("Ingresos: " + ingresos);

		if (edad < 28 && nivelEstudios > 3 && ingresos > 28000) {
			jasp = true;
		}
		System.out.println(jasp);
	}
}
