package repaso_funciones;

import java.util.Arrays;

public class r04_funciones {

	public static void main(String[] args) {

		int nums[] = { 1, 3, 5, 7, 9, 5 };
		Arrays.fill(nums, 0, 3, 2);

		for (int num : nums) {
			System.out.print(num + ", ");
		}
	}

}
