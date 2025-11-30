package repaso_Excepciones;

public class ejer_28 {
	public static void main(String[] args) {
		
		String cadena = "abc123acb";
		String textExtraido = cadena.substring(2, 6);
		try {
			int num = Integer.parseInt(textExtraido);
			System.out.println(num);
		} catch (ArithmeticException e) {
			System.out.println("Eso no es un número");
		}

	}
}
