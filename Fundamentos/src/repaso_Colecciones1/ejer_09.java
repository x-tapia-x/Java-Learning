package repaso_Colecciones1;

import java.util.ArrayList;

public class ejer_09 {

	public static void main(String[] args) {
		
		ArrayList<String> colores = new ArrayList<String>();
		colores.add("Amarillo");
		colores.add("Azul");
		colores.add("Rojo");
		colores.remove(1);
		System.out.println(colores.get(1));
		
	}

}
