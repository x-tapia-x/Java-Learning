package repaso_Colecciones1;

import java.util.LinkedList;

public class ejer_11 {

	public static void main(String[] args) {

		LinkedList<String> lista = new LinkedList<String>();
		lista.add("X");
		lista.add("Y");
		lista.addLast("Z");
		System.out.println(lista.getLast());

	}

}
