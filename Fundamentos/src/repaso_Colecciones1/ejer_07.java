package repaso_Colecciones1;

import java.util.HashSet;

public class ejer_07 {

	public static void main(String[] args) {
		
        HashSet<String> set = new HashSet<String>();
        set.add("Manzana");
        set.add("Banana");
        set.add("Manzana");
        System.out.println(set.size());
        
	}
}
