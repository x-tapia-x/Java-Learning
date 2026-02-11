package repaso_exp_2;

public class repaso_exp_02 {

	public static void main(String[] args) {
		
		try {
			int x = 10 / 0;
		} catch (ArithmeticException e) {
			System.out.print("A");
		} finally {
			System.out.print("F");
		}

	}

}
