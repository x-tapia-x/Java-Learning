package repaso_Colecciones1;

import java.util.HashMap;

public class ejer_20 {

	public static void main(String[] args) {

		String[] palabras = { "java", "python", "java", "c++", "python", "java" };
		HashMap<String, Integer> mapa = new HashMap<String, Integer>();

		for (String palabra : palabras) {
			if (mapa.containsKey(palabra)) {
				mapa.put(palabra, mapa.get(palabra) + 1);
			} else {
				mapa.put(palabra, 1);
			}
		}

		System.out.println(mapa.get("java"));

	}

}
