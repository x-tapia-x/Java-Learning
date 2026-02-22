package repaso_Colecciones1;

import java.util.ArrayList;

public class ejer_10 {

	public static void main(String[] args) {
		
		ArrayList<Integer> numeros = new ArrayList<Integer>();
		numeros.add(3);
		numeros.add(7);
		numeros.add(5);
		numeros.set(1, 10);
		System.out.println(numeros);
		
	}

}
