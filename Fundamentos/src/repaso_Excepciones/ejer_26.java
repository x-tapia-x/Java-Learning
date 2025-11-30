package repaso_Excepciones;

public class ejer_26 {
	public static void main(String[] args) {

		String cadena = "abc123acb";
		String textExtraido = cadena.substring(3, 6);
		try {
			int num = Integer.parseInt(textExtraido);
			System.out.println(num);
		} catch (NumberFormatException e) {
			System.out.println("Número no reconocido");
		} catch (ArithmeticException e) {
			System.out.println("Eso no es un número");
		}

	}
}
