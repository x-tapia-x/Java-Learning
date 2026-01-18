package repaso_funciones;

import java.util.Arrays;

public class r05_funciones {

	public static void main(String[] args) {
		
		int nums[] = { 1, 3, 5, 7, 9, 5 };
		Arrays.fill(nums, 1, 3, 2);
		Arrays.sort(nums);
		
		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i] + ", ");
		}
	}

}
