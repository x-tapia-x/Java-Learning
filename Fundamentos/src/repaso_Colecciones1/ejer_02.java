package repaso_Colecciones1;

import java.util.ArrayList;

public class ejer_02 {

	public static void main(String[] args) {

		ArrayList<Integer> nums = new ArrayList<Integer>();
		nums.add(5);
		nums.add(10);
		nums.remove(0);
		System.out.println(nums.get(0));

	}

}
