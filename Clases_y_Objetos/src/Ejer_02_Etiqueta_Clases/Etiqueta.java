package Ejer_02_Etiqueta_Clases;

public class Etiqueta {

	private int ancho = 6, altura = 3;
	private char caracter = '+';

	public Etiqueta() {
	}

	public void mostrarEtiqueta() {
		for (int i = 0; i < ancho; i++) {
			System.out.print(caracter);
		}

		System.out.println();
		System.out.print(caracter);
		for (int i = 0; i < ancho - 2; i++) {
			System.out.print(" ");
		}
		System.out.println(caracter);
		for (int i = 0; i < ancho; i++) {
			System.out.print(caracter);
		}
		System.out.println();
	}

	public void setCaracter(char c) {
		caracter = c;
	}
}
