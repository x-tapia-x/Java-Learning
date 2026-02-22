package repaso_Colecciones1;

import java.util.HashSet;

public class ejer_08 {

	public static void main(String[] args) {
		
		HashSet<Integer> nums = new HashSet<Integer>();
		nums.add(10);
		nums.add(20);
		nums.add(10);
		System.out.println(nums.contains(20));
		
	}

}
