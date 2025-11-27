package repaso_String;

public class ejer_10 {
	
	public static void main(String[] args) {
		System.out.println(buscar("examen"));
	}

	public static int buscar(String texto) {
		int pos = texto.indexOf("x");
		if (pos == -1) {
			return texto.length();
		}
		return pos;
	}

}
