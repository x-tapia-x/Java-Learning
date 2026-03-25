package ejercicios.ejer05;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		ArrayList<Poligono> poligonos = new ArrayList<Poligono>();
		poligonos.add(new Cuadrado(10));
		poligonos.add(new Cuadrado(7));
		poligonos.add(new Rectangulo(10, 15));
		poligonos.add(new Rectangulo(7, 8));
		poligonos.add(new Rectangulo(9, 8));
		poligonos.add(new Triangulo(5, 6, 7, 7, 5));
		poligonos.add(new Triangulo(5, 6, 6, 7, 6));
		poligonos.add(new Circulo(5));
		poligonos.add(new Circulo(7));

		for (Poligono poligono : poligonos) {
			System.out.println("Poligono: " + poligono.getClass().getSimpleName());
			System.out.println(" - Perimetro: " + poligono.perimetro());
			System.out.println(" - Area: " + poligono.area());
		}
	}

}
