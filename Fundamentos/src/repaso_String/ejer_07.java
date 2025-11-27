package repaso_String;


public class ejer_07 {
	
	public static void main(String[] args) {
		System.out.println(validar("  Hola  "));
	}

	public static boolean validar(String texto) {
		if (texto.trim().length() > 5) {
			return true;
		}
		return false;
	}

}
