package repaso_funciones;

import java.util.Arrays;
import java.util.Random;

public class r13_funciones {

	public static void main(String[] args) {

		int[] nums = { 2, -3, 5, 1, 8 };
		int[] positivos = new int[5];
		Random r = new Random();
		int num;
		int contPositivos = 0;
		for (int i = 0; i < nums.length; i++) {
			num = nums[i];
			if (num >= 0) {
				positivos[contPositivos] = num;
				contPositivos++;
			}
		}
		Arrays.sort(positivos, 0, contPositivos);
		for (int i = 0; i < contPositivos; i++) {
			System.out.println(positivos[i]);
		}

	}

}
