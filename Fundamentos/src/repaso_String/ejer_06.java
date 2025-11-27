package repaso_String;


public class ejer_06 {
	
	public static void main(String[] args) {
		contarA("programacion");
	}

	public static void contarA(String texto) {
		int contador = 0;
		for (int i = 0; i <= texto.length(); i++) {
			if (texto.charAt(i) == 'a') {
				contador++;
			}
		}
		System.out.println(contador);
	}
	
}
