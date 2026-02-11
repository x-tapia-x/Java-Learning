package repaso_exp_2;

public class repaso_exp_22 {

	public static void main(String[] args) {
		
		try {
			int[] nums = { 1, 2, 3 };
			System.out.print(nums[5]);
			System.out.println("A");
		} catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			System.out.print("B");
		} finally {
			System.out.print("C");
		}
		System.out.print("D");
		
		
	}

}
