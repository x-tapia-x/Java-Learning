package repaso_Excepciones;

public class ejer_21 {
	public static void main(String[] args) {
		
		try {
			throw new Exception();
		 } catch (Exception e) {
			System.out.println("Error capturado");
		 }

	}
}
