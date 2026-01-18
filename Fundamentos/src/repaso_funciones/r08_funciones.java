package repaso_funciones;

public class r08_funciones {

	public static void main(String[] args) {
		
		int[] nums = { 1, 3, 5, 6, 3, 5, 3, 7, 6, 4, 3, 7 };
		int[] freq = new int[10];

		for (int i = 0; i < nums.length; i++) {
			freq[nums[i]]++;
		}
		System.out.println(freq[3]);
		
	}

}
