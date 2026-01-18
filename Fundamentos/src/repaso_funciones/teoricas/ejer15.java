package repaso_funciones.teoricas;

public class ejer15 {

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3 };
		modificar(nums);
		System.out.println(nums[0]);
	}

	public static void modificar(int[] arr) {
		arr[0] = 5;
	}

}
