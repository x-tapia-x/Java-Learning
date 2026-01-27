package repaso_funciones;

import java.util.Arrays;

public class r06_funciones {

	public static void main(String[] args) {

		int[] nums = { 1, 2, 3, 4, 5, 6 };
		int pos = Arrays.binarySearch(nums, 3);
		System.out.println(pos);


		for (int num : nums) {
			System.out.print(num + ", ");
		}

	}
}
