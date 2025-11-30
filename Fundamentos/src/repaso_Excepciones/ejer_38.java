package repaso_Excepciones;

public class ejer_38 {
	public static void main(String[] args) {
		
		
		int num = Integer.parseInt("-5");
		try {
			if (num < 0) {
				throw new negativeNumberException("Número negativo");
			}
			System.out.println("Número correcto");
		} catch (negativeNumberException e) {
			System.out.println("Error: " + e.getMessage());
		}

		
	}
}
