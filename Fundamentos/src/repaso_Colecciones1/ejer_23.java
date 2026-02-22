package repaso_Colecciones1;

import java.util.LinkedList;

public class ejer_23 {
	public static void main(String[] args) {

		LinkedList<Persona> lista = new LinkedList<>();
		lista.add(new Persona("Ana", 20));
		lista.add(new Persona("Luis", 25));

		int suma = 0;
		for (Persona p : lista) {
			suma += p.getEdad();
		}
		System.out.println(suma);

	}

}
