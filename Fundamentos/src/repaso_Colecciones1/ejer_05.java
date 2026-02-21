package repaso_Colecciones1;

import java.util.HashMap;

public class ejer_05 {

	public static void main(String[] args) {
		
        HashMap<String, Integer> mapa = new HashMap<>();
        mapa.put("Juan", 25);
        mapa.put("Ana", 30);
        System.out.println(mapa.get("Ana"));
        
	}

}
