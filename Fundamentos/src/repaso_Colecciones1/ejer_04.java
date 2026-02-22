package repaso_Colecciones1;

import java.util.LinkedList;

public class ejer_04 {

	public static void main(String[] args) {

		LinkedList<Integer> nums = new LinkedList<Integer>();
		nums.add(1);
		nums.add(2);
		nums.add(3);
		nums.removeLast();
		System.out.println(nums);

	}

}
