package repaso_funciones;

import java.util.Arrays;

public class r14_funciones {

	public static void main(String[] args) {
	    int[] nums = { 3, 1, 4, 1, 5 };

	    procesar(nums);

	    int pos = Arrays.binarySearch(nums, 1);
	    System.out.println(pos);
	}
	
	public static void procesar(int[] v) {
	    Arrays.fill(v, 0, 2, -1);
	    Arrays.sort(v);
	}


}
