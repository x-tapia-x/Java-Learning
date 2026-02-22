package repaso_Colecciones1;

import java.util.HashMap;

public class ejer_14 {

	public static void main(String[] args) {
		
		HashMap<Integer, String> mapa = new HashMap<Integer, String>();
		mapa.put(1, "Uno");
		mapa.put(2, "Dos");
		mapa.put(1, "Primero");
		System.out.println(mapa.get(1));
		
	}
}
