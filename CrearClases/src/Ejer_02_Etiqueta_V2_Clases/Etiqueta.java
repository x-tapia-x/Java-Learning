package Ejer_02_Etiqueta_V2_Clases;

public class Etiqueta {

	private int ancho, altura;
	private char caracter;

	public Etiqueta(char c, int anch, int alt) {
		caracter = c;
		ancho = anch;
		altura = alt;
	}

	public void dibujar() {
		for (int i = 0; i < altura; i++) {
			for (int j = 0; j < ancho; j++) {
				System.out.print(caracter);
			}
			System.out.println();
		}
	}

	public void dibujarCarcasa() {
		for (int i = 0; i < altura; i++) {
			for (int j = 0; j < ancho; j++) {
				if (i == 0 || i == altura - 1) {
					System.out.print(caracter);
				} else {
					if (j == 0 || j == ancho - 1) {
						System.out.print(caracter);
					} else {
						System.out.print(' ');
					}
				}
			}
			System.out.println();
		}
	}

	public void setCaracter(char c) {
		caracter = c;
	}
}
