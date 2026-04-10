package ejercicios.Ejer_01;

import java.util.Arrays;

public class ArrayReales implements Estadisticas {
	private double[] nums;

	public ArrayReales(double[] nums) {
		this.nums = nums;
	}

	public double minimo() {
		double min = nums[0];
		for (int i = 0; i < nums.length; i++) {
			double d = nums[i];
			if (d < min) {
				min = d;
			}
		}
		return min;
	};

	public double maximo() {
		double max = nums[0];
		for (int i = 0; i < nums.length; i++) {
			double d = nums[i];
			if (d > max) {
				max = d;
			}
		}
		return max;
	};

	public double sumatorio() {
		double total = 0;
		for (int i = 0; i < nums.length; i++) {
			double d = nums[i];
			total += d;
		}
		return total;
	}

	@Override
	public String toString() {
		return "ArrayReales [nums=" + Arrays.toString(nums) + "]";
	};

}
