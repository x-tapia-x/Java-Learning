package repaso_Colecciones1;

import java.util.ArrayList;

public class ejer_17 {

	public static void main(String[] args) {
		
		ArrayList<Integer> nums = new ArrayList<Integer>();
		nums.add(3);
		nums.add(4);
		nums.add(7);
		nums.add(10);
		nums.add(12);
		int suma = 0;
		for (int i = 0; i < nums.size(); i++) {
			if (nums.get(i) % 2 == 0) {
				suma += nums.get(i);
			}
		}
		System.out.println(suma);
		
	}
}
