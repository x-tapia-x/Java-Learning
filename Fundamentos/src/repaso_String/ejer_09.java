package repaso_String;

public class ejer_09 {
	
	public static void main(String[] args) {
		System.out.println(transformar("ABCDEFG"));
	}

	public static String transformar(String texto) {
		String resultado = "";
		for (int i = 0; i < texto.length(); i++) {
			if (i % 2 == 0) {
				resultado += texto.charAt(i);
			}
		}
		return resultado;
	}

}
