package repaso_exp_2;

public class repaso_exp_21 {

	public static void main(String[] args) {
		try {
			int division = 10 / 0;
		} catch (ArithmeticException e) {
			e.printStackTrace();
		}
		System.out.println("Programa continúa...");
	}

}
