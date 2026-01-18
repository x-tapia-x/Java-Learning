package repaso_funciones.teoricas;

import java.util.Arrays;

public class ejer18 {

	public static void main(String[] args) {
		
		int[] arr = {2, 4, 6, 8};
		Arrays.sort(arr);
		int pos = Arrays.binarySearch(arr, 6);
		System.out.println(pos);

	}
}
