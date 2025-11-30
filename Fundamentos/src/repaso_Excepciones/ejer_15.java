package repaso_Excepciones;

public class ejer_15 {
	public static void main(String[] args) {

		try {
			int a = 5 / 0;
		} catch (ArithmeticException e) {
			System.out.println("Error");
		}

	}
}
