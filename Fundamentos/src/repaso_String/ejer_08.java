package repaso_String;

public class ejer_08 {
	public static void main(String[] args) {
		
		String palabra = "Java";

		for (int i = palabra.length() - 1; i >= 0; i--) {
			System.out.print(palabra.charAt(i));
		}
		
	}

}
