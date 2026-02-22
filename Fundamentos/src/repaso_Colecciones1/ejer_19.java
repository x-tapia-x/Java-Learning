package repaso_Colecciones1;

import java.util.LinkedList;

public class ejer_19 {

	public static void main(String[] args) {
		
		LinkedList<Integer> nums = new LinkedList<Integer>();
		nums.add(2);
		nums.add(6);
		nums.add(8);
		nums.add(4);
		nums.add(7);
		nums.add(1);
		for (int i = 0; i < nums.size(); i++) {
			if (nums.get(i) > 5) {
				nums.remove(i);
				i--; // Ajustar índice después de eliminar
			}
		}
		System.out.println(nums);
		
	}
}
