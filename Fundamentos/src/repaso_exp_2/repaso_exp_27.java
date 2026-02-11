package repaso_exp_2;

public class repaso_exp_27 {

	public static void main(String[] args) {
		
		try {
			throw new ArithmeticException("Excepción en try");
		} catch (ArithmeticException e) {
			System.out.print("A");
			throw new RuntimeException("Excepción en catch");
		} finally {
			System.out.print("B");
			throw new NullPointerException("Excepción en finally");
		}
		
	}

}
