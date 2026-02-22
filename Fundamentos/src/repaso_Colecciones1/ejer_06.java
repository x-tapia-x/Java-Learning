package repaso_Colecciones1;

import java.util.HashMap;

public class ejer_06 {

	public static void main(String[] args) {
		
		HashMap<String, String> mapa = new HashMap<String, String>();
		mapa.put("A", "Rojo");
		mapa.put("B", "Verde");
		mapa.put("A", "Azul");
		System.out.println(mapa.get("A"));
	
	
	}

}
