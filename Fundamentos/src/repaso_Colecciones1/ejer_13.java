package repaso_Colecciones1;

import java.util.HashMap;

public class ejer_13 {

	public static void main(String[] args) {
        HashMap<String, String> mapa = new HashMap<>();
        mapa.put("A", "Manzana");
        mapa.put("B", "Banana");
        mapa.put("C", "Cereza");
        System.out.println(mapa.get("B"));
	}

}
