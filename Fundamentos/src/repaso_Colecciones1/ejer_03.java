package repaso_Colecciones1;

import java.util.LinkedList;

public class ejer_03 {

	public static void main(String[] args) {
		
		LinkedList<String> lista = new LinkedList<String>();
		lista.add("A");
		lista.add("B");
		lista.addFirst("C");
		System.out.println(lista.get(0));
		
	}
}
